class Test {

	// 回文かどうか判定するメソッド
	public static boolean isPalindrome(String str) {

		// 判定対象の文字列が不正な場合
		if (str == null || str.isEmpty()) {
			throw new IllegalArgumentException("文字列がnullまたは空文字です。");
		}

		// 文字列のチェック位置を初期化
		int left = 0;
		int right = str.length();

		// 文字列を両端からチェック
		while (left < right) {
			// 左側と右側の文字が一致しなかったら回文ではない
			if (str.charAt(left) != str.charAt(right)) {
				return false;
			}
			// 1つ内側の文字に移動
			left++;
			right--;
		}

		// すべて一致したため回文
		return true;
	}

}