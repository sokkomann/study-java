package classTest;
//게시글과 댓글 정보를 받아서 추가한다.
//게시글에서는 댓글의 전체 개수를 계산할 수 있다.

//게시글(Post)
//번호
//제목
//내용

//댓글(Reply)
//번호
//내용
public class ClassTask08 {
	public static void main(String[] args) {
		Reply[] arRep = {
			new Reply(55, "굿"),
			new Reply(1,"ㅇㅇㅇ"),
			new Reply(6,"ㄴㄴㄴ")
		};
		Post po1 = new Post(5787, "자바기초", "자바는 어쩌고",arRep);
		System.out.println(po1.replyCount);
	
	}
}
