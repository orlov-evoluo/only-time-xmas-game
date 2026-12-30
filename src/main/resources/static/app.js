const cardsEl = document.getElementById("cards");
const resultEl = document.getElementById("result");
const resultTextEl = document.getElementById("result-text");
const resultIdEl = document.getElementById("result-id");
const drawBtn = document.getElementById("draw-btn");
const langButtons = document.querySelectorAll(".lang-btn");

const I18N = {
    ru: {
        title: "Новогодние предсказания",
        eyebrow: "Игра на 2027 год",
        lead: "Выберите карточку или получите случайное предсказание.",
        draw: "Вытянуть предсказание",
        cards: "Все карточки",
        card: "Карточка",
        number: "№"
    },
    en: {
        title: "New Year fortunes",
        eyebrow: "Game for 2027",
        lead: "Pick a card or draw a random fortune.",
        draw: "Draw a fortune",
        cards: "All cards",
        card: "Card",
        number: "No."
    }
};

let lang = localStorage.getItem("game.lang") === "en" ? "en" : "ru";
let currentFortuneId = null;

function t(key) {
    return I18N[lang][key];
}

function applyStaticText() {
    document.documentElement.lang = lang;
    document.title = t("title");
    document.querySelectorAll("[data-i18n]").forEach((node) => {
        node.textContent = t(node.dataset.i18n);
    });
    langButtons.forEach((button) => {
        button.classList.toggle("active", button.dataset.lang === lang);
    });
}

function showFortune(fortune) {
    currentFortuneId = fortune.id;
    resultTextEl.textContent = fortune.text;
    resultIdEl.textContent = t("card") + " " + fortune.id;
    resultEl.classList.remove("hidden");
    document.querySelectorAll(".card.selected").forEach((card) => card.classList.remove("selected"));
    const selected = document.querySelector('.card[data-id="' + fortune.id + '"]');
    if (selected) {
        selected.classList.add("selected");
    }
}

async function loadFortunes() {
    const response = await fetch("/api/fortunes?lang=" + lang);
    const fortunes = await response.json();
    cardsEl.innerHTML = fortunes.map((fortune) => `
        <article class="card" data-id="${fortune.id}">
            <div class="heart">❤</div>
            <div class="card-id">${t("number")} ${fortune.id}</div>
            <p>${fortune.text}</p>
        </article>
    `).join("");
    if (currentFortuneId !== null) {
        const selected = fortunes.find((fortune) => fortune.id === currentFortuneId);
        if (selected) {
            showFortune(selected);
        }
    }
}

async function setLanguage(nextLang) {
    lang = nextLang === "en" ? "en" : "ru";
    localStorage.setItem("game.lang", lang);
    applyStaticText();
    await loadFortunes();
}

drawBtn.addEventListener("click", async () => {
    const response = await fetch("/api/fortunes/random?lang=" + lang);
    showFortune(await response.json());
});

cardsEl.addEventListener("click", async (event) => {
    const card = event.target.closest(".card");
    if (!card) {
        return;
    }
    const response = await fetch("/api/fortunes/" + card.dataset.id + "?lang=" + lang);
    showFortune(await response.json());
});

langButtons.forEach((button) => {
    button.addEventListener("click", () => setLanguage(button.dataset.lang));
});

applyStaticText();
loadFortunes();
