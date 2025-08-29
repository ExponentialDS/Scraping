import requests
from bs4 import BeautifulSoup

def scrape_quotes(url: str = "http://quotes.toscrape.com/"):
    resp = requests.get(url, timeout=15)
    resp.raise_for_status()
    soup = BeautifulSoup(resp.text, "html.parser")
    items = []
    for q in soup.select(".quote"):
        text = q.select_one(".text").get_text(strip=True)
        author = q.select_one(".author").get_text(strip=True)
        items.append({"text": text, "author": author})
    return items

if __name__ == "__main__":
    for item in scrape_quotes():
        print(f'{item["text"]} — {item["author"]}')
