package org.sopt.play.presentation.post.component

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.sopt.play.core.designsystem.theme.Gray1
import org.sopt.play.core.designsystem.theme.Gray3
import org.sopt.play.core.designsystem.theme.Gray5
import org.sopt.play.core.designsystem.theme.PlaySoptTheme
import org.sopt.play.core.designsystem.theme.SoptTypography

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun PostCard(
    author: String,
    createdAt: String,
    title: String,
    content: String,
    onClick: () -> Unit,
    onLongClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(Gray1)
            .combinedClickable(
                onClick = onClick,
                onLongClick = onLongClick,
            )
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Text(
                text = author,
                style = SoptTypography.m12,
                color = Gray3,
            )
            VerticalDivider(
                modifier = Modifier.height(12.dp),
                thickness = 1.dp,
                color = Gray3,
            )
            Text(
                text = createdAt,
                style = SoptTypography.m12,
                color = Gray3,
            )
        }

        // 상세 화면이 없어서 제목과 본문을 자르지 않고 전부 보여줘요
        Column(
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Text(
                text = title,
                style = SoptTypography.m16,
                color = Gray5,
            )
            Text(
                text = content,
                style = SoptTypography.m14,
                color = Gray5,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PostCardPreview() {
    PlaySoptTheme {
        PostCard(
            author = "김솝트",
            createdAt = "2026.11.25",
            title = "제목",
            content = "본문입니다.",
            onClick = {},
            onLongClick = {},
        )
    }
}
