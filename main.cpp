#include <array>
#include <iostream>
#include <ranges>
#include <vector>

// C++26: 增强的 constexpr 范围操作（基于静态数组，避免动态内存）
constexpr int constexpr_range_sum(std::array<int, 5> arr) {
  int sum = 0;
  // C++26 支持 constexpr 范围内的 for 循环
  for (int num : arr | std::views::filter([](int x) { return x > 2; })) {
    sum += num;
  }
  return sum;
}

// C++26: std::views::chunk_by 稳定支持（分组相邻元素）
void test_chunk_by() {
  std::vector<int> nums = {1, 1, 2, 2, 2, 3, 3, 4};
  auto groups =
      nums | std::views::chunk_by([](int a, int b) { return a == b; });

  std::cout << "C++26 views::chunk_by grouping result:\n";
  for (const auto &group : groups) {
    for (int n : group) {
      std::cout << n << " ";
    }
    std::cout << "\n";
  }
}
int main() {
  // 1. 测试 constexpr 范围过滤+求和
  constexpr std::array<int, 5> arr = {1, 3, 5, 2, 4};
  constexpr int sum = constexpr_range_sum(arr);
  std::cout << "Constexpr sum (filter elements > 2): " << sum << "\n\n";

  // 2. 测试 views::chunk_by 分组
  test_chunk_by();

  return 0;
}