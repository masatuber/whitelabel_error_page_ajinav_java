package com.example.demo.repository;

import com.example.demo.entity.Review;

public interface ReviewRepository {
  // DBの登録用にメソッド用意
  void add(Review review);
}
