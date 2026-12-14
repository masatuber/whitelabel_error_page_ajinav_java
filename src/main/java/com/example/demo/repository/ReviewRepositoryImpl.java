// レポジトリはDB連携を集約する
package com.example.demo.repository;

import org.springframework.stereotype.Repository;
import com.example.demo.entity.Review; // エンティティレビューからメソッドオーバーライドするから引数も同じのため
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate; // DBのインポート

@Repository
@RequiredArgsConstructor // 初期化のコンストラクタ自動生成
public class ReviewRepositoryImpl implements ReviewRepository {
  private final JdbcTemplate jdbcTemplate;

  @Override
  public void add(Review review) {
    String sql = " INSERT INTO t_review " +
        " (restaurant_id, user_id, visit_date, rating, comment) " +
        "VALUES(?, ?, ?, ?, ?)";
    // ?はプレースホルダーで後からプログラムで値を設定するという意味

// データベースのデータを変更する SQLを実行するメソッド
// メソッド名は update だが INSERT や DELETE にも使う：CRUD ごとに別メソッドがあるわけではないため、渡す SQL の種類で処理を判断
    jdbcTemplate.update(sql,
      // プレースホルダーに設定する値, DTOのReview型 reviewからgetterで値を取得してアップデートに渡す
        review.getRestaurantId(),
        review.getUserId(),
        review.getVisitDate(),
        review.getRating(),
        review.getComment());

  }
}
