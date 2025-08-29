# gem install nokogiri
require "nokogiri"
require "open-uri"

url = "http://quotes.toscrape.com/"
doc = Nokogiri::HTML(URI.open(url))

doc.css(".quote").each do |q|
  text = q.at_css(".text")&.text&.strip
  author = q.at_css(".author")&.text&.strip
  puts "#{text} — #{author}"
end
