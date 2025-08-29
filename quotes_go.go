// go get -u github.com/gocolly/colly
package main

import (
	"fmt"
	"log"
	"github.com/gocolly/colly"
)

func main() {
	c := colly.NewCollector(
		colly.AllowedDomains("quotes.toscrape.com"),
	)

	c.OnHTML(".quote", func(e *colly.HTMLElement) {
		text := e.ChildText(".text")
		author := e.ChildText(".author")
		fmt.Printf("%s — %s\n", text, author)
	})

	c.OnError(func(_ *colly.Response, err error) {
		log.Println("Error:", err)
	})

	if err := c.Visit("http://quotes.toscrape.com/"); err != nil {
		log.Fatal(err)
	}
}
