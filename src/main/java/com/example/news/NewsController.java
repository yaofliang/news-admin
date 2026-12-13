package com.example.news;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/api/news")
public class NewsController {
    private final NewsRepository repository;
    public NewsController(NewsRepository repository) { this.repository=repository; }
    @GetMapping public List<News> list(@RequestParam(required=false) String q) {
        return q == null || q.trim().isEmpty() ? repository.findAllByOrderByCreatedAtDesc() : repository.findByTitleContainingIgnoreCaseOrContentContainingIgnoreCaseOrderByCreatedAtDesc(q,q);
    }
    @GetMapping("/{id}") public News get(@PathVariable Long id) { return find(id); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public News create(@RequestBody NewsInput input) { validate(input); return repository.save(new News(input.getTitle(),input.getCategory(),input.getAuthor(),input.getContent())); }
    @PutMapping("/{id}") public News update(@PathVariable Long id,@RequestBody NewsInput input) { validate(input); News news=find(id); news.update(input.getTitle(),input.getCategory(),input.getAuthor(),input.getContent()); return repository.save(news); }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id) { repository.delete(find(id)); }
    private News find(Long id){return repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"新闻不存在"));}
    private void validate(NewsInput input){ if(input.getTitle()==null||input.getTitle().trim().isEmpty()||input.getCategory()==null||input.getCategory().trim().isEmpty()||input.getAuthor()==null||input.getAuthor().trim().isEmpty()||input.getContent()==null||input.getContent().trim().isEmpty()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"标题、分类、作者和正文均为必填项"); }
    public static class NewsInput {
        private String title, category, author, content;
        public String getTitle(){return title;} public void setTitle(String value){title=value;}
        public String getCategory(){return category;} public void setCategory(String value){category=value;}
        public String getAuthor(){return author;} public void setAuthor(String value){author=value;}
        public String getContent(){return content;} public void setContent(String value){content=value;}
    }
}
