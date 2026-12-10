package org.sopt.play.presentation.post

import org.sopt.play.presentation.post.model.PostItem

data class PostUiState(
    val posts: List<PostItem> = emptyList(),
    // 검색창에 입력 중인 값
    val keyword: String = "",
    // 실제로 검색한 값 (null이면 전체 목록)
    val searchedKeyword: String? = null,
    val isLoading: Boolean = false,
    val editor: PostEditorState? = null,
    val deleteTargetId: Long? = null,
) {
    // 검색했는데 결과가 없을 때만 Empty UI를 보여줌
    val isSearchResultEmpty: Boolean
        get() = searchedKeyword != null && posts.isEmpty() && !isLoading
}
