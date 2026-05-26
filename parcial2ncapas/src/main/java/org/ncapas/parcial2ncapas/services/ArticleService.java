package org.ncapas.parcial2ncapas.services;

import org.ncapas.parcial2ncapas.domain.dto.request.ArticleRequest;
import org.ncapas.parcial2ncapas.domain.dto.response.GeneralResponse;
import org.ncapas.parcial2ncapas.domain.dto.response.article.ArticleResponse;

import java.util.List;

public interface ArticleService {
    GeneralResponse<ArticleResponse> createArticle(ArticleRequest dto);
    GeneralResponse<ArticleResponse> getArticleById(Integer id);
    GeneralResponse<ArticleResponse> updateArticle(ArticleRequest dto);
    GeneralResponse<String> deleteArticleById(Integer id);
}
