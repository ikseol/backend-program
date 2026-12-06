// 삭제 버튼
const deleteBtn = document.querySelector('#delete-btn');
// ID가 딜리트버튼인 요소를 찾아 돔 객체를 받음

if (deleteBtn) {
    deleteBtn.addEventListener('click', (e) => {
        // 삭제할 글의 id는 태그의 id(#)가 articleId인 태그의 value
        const id = document.querySelector('#article-id').value;


        // backend server에 delete 요청을 보낸다.  /
        // 글 삭제 : blogApiController에 구현해둔 삭제에 호출 보내고
        fetch(`/api/articles/${id}`, {method : 'DELETE'}).then(
            res => {
                alert('삭제가 완료되었습니다.');
                location.replace('/articles');
                // 삭제가 완료되면 메시지 띄우고 홈으로 돌아감.
            }
        )

        // fetch() : 요청 보냄
        // then()  : 요청 성공 시 실행
    })
}

// 수정 기능
const modifyButton = document.getElementById('modify-btn');

if (modifyButton) {
    modifyButton.addEventListener('click', event => {
        let params = new URLSearchParams(location.search);
        let id = params.get('id');

        fetch(`/api/articles/${id}`, {
            method: 'PUT',
            headers: {
                "Content-Type": "application/json",
            },
            body: JSON.stringify({
                title: document.getElementById('title').value,
                content: document.getElementById('content').value
            })
        })
            .then(() => {
                alert('수정이 완료되었습니다.');
                location.replace(`/articles/${id}`);
            });
    });
}

// 생성 기능
const createButton = document.getElementById('create-btn');

if (createButton) {
    createButton.addEventListener('click', event => {
        fetch('/api/articles', {
            method: 'POST',
            headers: {
                "Content-Type": "application/json",
            },
            body: JSON.stringify({
                title: document.getElementById('title').value,
                content: document.getElementById('content').value
            })
        })
            .then(() => {
                alert('등록 완료되었습니다.');
                location.replace('/articles');
            });
    });
}