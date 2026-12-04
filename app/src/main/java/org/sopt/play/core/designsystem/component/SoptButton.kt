package org.sopt.play.core.designsystem.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.sopt.play.core.designsystem.theme.Black
import org.sopt.play.core.designsystem.theme.Gray1
import org.sopt.play.core.designsystem.theme.Gray3
import org.sopt.play.core.designsystem.theme.Gray5
import org.sopt.play.core.designsystem.theme.PlaySoptTheme
import org.sopt.play.core.designsystem.theme.SoptTypography

// 피그마 DS Button: Primary(검정) / Secondary(연회색) / Disabled
enum class SoptButtonType {
    PRIMARY,
    SECONDARY,
}

@Composable
fun SoptButton(
    text: String,
    enabled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    type: SoptButtonType = SoptButtonType.PRIMARY,
) {
    val containerColor = when {
        !enabled -> Gray1
        type == SoptButtonType.PRIMARY -> Black
        else -> Gray1
    }
    val contentColor = when {
        !enabled -> Gray3
        type == SoptButtonType.PRIMARY -> Gray1
        else -> Gray5
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape = CircleShape)
            .background(containerColor)
            .clickable(enabled = enabled, onClick = onClick)
            // 피그마 버튼 높이 49 = 위아래 패딩 16 + 글자 높이(sb14 × 1.2)
            .padding(vertical = 16.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = text,
            style = SoptTypography.sb14,
            color = contentColor,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SoptButtonPreview() {
    PlaySoptTheme {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            SoptButton(
                text = "Primary",
                enabled = true,
                onClick = {},
            )
            SoptButton(
                text = "Secondary",
                enabled = true,
                onClick = {},
                type = SoptButtonType.SECONDARY,
            )
            SoptButton(
                text = "Disabled",
                enabled = false,
                onClick = {},
            )
        }
    }
}
