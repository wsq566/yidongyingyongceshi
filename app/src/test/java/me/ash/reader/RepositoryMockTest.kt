package me.ash.reader

import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class RepositoryMockTest {

    private val mockArticleDao = mockk<ArticleDao>()
    private val articleRepository = ArticleRepository(mockArticleDao)

    @Test
    fun testGetArticleById() = runTest {
        val testArticle = Article(
            id = 1,
            title = "测试文章标题",
            content = "这是一篇测试文章的内容",
            url = "https://test.com/article/1"
        )
        coEvery { mockArticleDao.getArticleById(1) } returns testArticle

        val result = articleRepository.getArticleById(1)

        assertEquals(1, result.id)
        assertEquals("测试文章标题", result.title)
        coVerify(exactly = 1) { mockArticleDao.getArticleById(1) }
    }

    @Test
    fun testInsertArticle() = runTest {
        val testArticle = Article(
            id = 2,
            title = "新文章",
            content = "这是一篇新文章",
            url = "https://test.com/article/2"
        )
        coEvery { mockArticleDao.insertArticle(testArticle) } returns Unit

        articleRepository.insertArticle(testArticle)

        coVerify(exactly = 1) { mockArticleDao.insertArticle(testArticle) }
    }
}

data class Article(
    val id: Int,
    val title: String,
    val content: String,
    val url: String
)

interface ArticleDao {
    suspend fun getArticleById(id: Int): Article
    suspend fun insertArticle(article: Article)
}

class ArticleRepository(private val articleDao: ArticleDao) {
    suspend fun getArticleById(id: Int): Article {
        return articleDao.getArticleById(id)
    }

    suspend fun insertArticle(article: Article) {
        articleDao.insertArticle(article)
    }
}