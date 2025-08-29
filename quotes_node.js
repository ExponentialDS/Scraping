// npm i axios cheerio
const axios = require("axios");
const cheerio = require("cheerio");

async function scrapeQuotes(url = "http://quotes.toscrape.com/") {
  const { data } = await axios.get(url, { timeout: 15000 });
  const $ = cheerio.load(data);
  const items = [];
  $(".quote").each((_, el) => {
    const text = $(el).find(".text").text().trim();
    const author = $(el).find(".author").text().trim();
    items.push({ text, author });
  });
  return items;
}

scrapeQuotes()
  .then(items => items.forEach(i => console.log(`${i.text} — ${i.author}`)))
  .catch(err => {
    console.error("Error:", err.message);
    process.exit(1);
  });
