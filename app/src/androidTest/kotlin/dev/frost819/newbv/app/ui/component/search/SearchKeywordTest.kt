package dev.frost819.newbv.app.ui.component.search

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.width
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.click
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performTouchInput
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.google.common.truth.Truth.assertThat
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import androidx.tv.material3.MaterialTheme as TvMaterialTheme

/**
 * [SearchKeyword] 的插桩测试。
 *
 * 回归：TV Material3 的 DenseListItem 只处理 D-Pad 确认键，热搜/建议/历史
 * 列表项必须通过 touchClickable 响应鼠标与触屏点击。
 */
@RunWith(AndroidJUnit4::class)
class SearchKeywordTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun pointerClick_triggersOnClick() {
        var clicks = 0
        composeRule.setContent {
            TvMaterialTheme {
                Box(modifier = Modifier.fillMaxSize().width(300.dp)) {
                    SearchKeyword(
                        keyword = "测试关键词",
                        onClick = { clicks++ },
                    )
                }
            }
        }
        composeRule.waitForIdle()

        composeRule.onNodeWithText("测试关键词").performTouchInput { click() }
        composeRule.waitForIdle()

        assertThat(clicks).isEqualTo(1)
    }
}
