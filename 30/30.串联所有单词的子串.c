/*
 * @lc app=leetcode.cn id=30 lang=c
 *
 * [30] 串联所有单词的子串
 */
#include <stdbool.h>
#include <stdlib.h>
#include <string.h>


// @lc code=start
/**
 * Note: The returned array must be malloced, assume caller calls free().
 */


// 哈希表节点结构
typedef struct HashNode {
  const char *key; // 改为const char*，避免修改，区分栈/堆内存
  int val;
  struct HashNode *next;
} HashNode;

// 哈希表结构
typedef struct HashMap {
  HashNode **buckets;
  int bucketSize;
  int size;
} HashMap;

// 哈希函数（简单字符串哈希）
unsigned int hash(const char *key) {
  unsigned long h = 0;
  while (*key) {
    h = h * 31 + *key++;
  }
  return h;
}

// 创建哈希表
HashMap *hashMapCreate(int bucketSize) {
  HashMap *map = (HashMap *)malloc(sizeof(HashMap));
  map->bucketSize = bucketSize;
  map->size = 0;
  map->buckets = (HashNode **)calloc(bucketSize, sizeof(HashNode *));
  return map;
}

// 哈希表插入/更新（key为const，不拷贝，仅window表用拷贝）
void hashMapPut(HashMap *map, const char *key, int val) {
  unsigned int idx = hash(key) % map->bucketSize;
  HashNode *node = map->buckets[idx];
  while (node != NULL) {
    if (strcmp(node->key, key) == 0) {
      node->val = val;
      return;
    }
    node = node->next;
  }
  // 不存在则新建节点
  node = (HashNode *)malloc(sizeof(HashNode));
  node->key = key; // base表直接用原key，window表用strdup后的key
  node->val = val;
  node->next = map->buckets[idx];
  map->buckets[idx] = node;
  map->size++;
}

// 哈希表获取值，不存在返回0
int hashMapGet(HashMap *map, const char *key) {
  if (map == NULL || key == NULL)
    return 0; // 空指针保护
  unsigned int idx = hash(key) % map->bucketSize;
  HashNode *node = map->buckets[idx];
  while (node != NULL) {
    if (strcmp(node->key, key) == 0) {
      return node->val;
    }
    node = node->next;
  }
  return 0;
}

// 哈希表判断是否包含key
bool hashMapContainsKey(HashMap *map, const char *key) {
  return hashMapGet(map, key) != 0;
}

// 哈希表清空（仅window表调用，base表不调用）
void hashMapClear(HashMap *map) {
  if (map == NULL)
    return;
  for (int i = 0; i < map->bucketSize; i++) {
    HashNode *node = map->buckets[i];
    while (node != NULL) {
      HashNode *tmp = node;
      node = node->next;
      free((void *)tmp->key); // 仅window表的key是malloc的，安全释放
      free(tmp);
    }
    map->buckets[i] = NULL;
  }
  map->size = 0;
}

// 哈希表销毁（base表调用，不释放key，仅释放节点）
void hashMapFree(HashMap *map, bool isBase) {
  if (map == NULL)
    return;
  for (int i = 0; i < map->bucketSize; i++) {
    HashNode *node = map->buckets[i];
    while (node != NULL) {
      HashNode *tmp = node;
      node = node->next;
      if (!isBase) { // 仅window表释放key
        free((void *)tmp->key);
      }
      free(tmp);
    }
    map->buckets[i] = NULL;
  }
  free(map->buckets);
  free(map);
}

/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
int *findSubstring(char *s, char **words, int wordsSize, int *returnSize) {
  *returnSize = 0;
  int *res = (int *)malloc(sizeof(int) * 100000); // 预分配大空间

  if (s == NULL || strlen(s) == 0 || words == NULL || wordsSize == 0) {
    return res;
  }

  int wordLen = strlen(words[0]);
  int wordCount = wordsSize;
  int sLen = strlen(s);
  int totalLen = wordLen * wordCount;

  // 构建base哈希表，统计words中单词出现次数（key直接用原字符串，不拷贝）
  HashMap *base = hashMapCreate(wordsSize * 2);
  for (int i = 0; i < wordsSize; i++) {
    int cnt = hashMapGet(base, words[i]);
    hashMapPut(base, words[i], cnt + 1);
  }

  // 按单词长度分组滑动窗口
  for (int i = 0; i < wordLen; i++) {
    int left = i;
    int cnt = 0;
    HashMap *window = hashMapCreate(wordsSize * 2);

    for (int right = i; right + wordLen <= sLen; right += wordLen) {
      // 截取当前单词（分配内存，拷贝字符串）
      char *w = (char *)malloc(sizeof(char) * (wordLen + 1));
      strncpy(w, s + right, wordLen);
      w[wordLen] = '\0';

      // 情况1：单词不存在，清空窗口重置
      if (!hashMapContainsKey(base, w)) {
        hashMapClear(window);
        cnt = 0;
        left = right + wordLen;
        free(w);
        continue;
      }

      // 情况2：单词存在，加入窗口（w是malloc的，直接给put）
      int wCnt = hashMapGet(window, w);
      hashMapPut(window, w, wCnt + 1);
      cnt++;

      // 情况3：单词次数超标，收缩左边界
      while (hashMapGet(window, w) > hashMapGet(base, w)) {
        char *leftW = (char *)malloc(sizeof(char) * (wordLen + 1));
        strncpy(leftW, s + left, wordLen);
        leftW[wordLen] = '\0';

        int leftCnt = hashMapGet(window, leftW);
        hashMapPut(window, leftW, leftCnt - 1);
        cnt--;
        left += wordLen;

        // 注意：leftW的内存由window表管理，这里不free，clear时统一释放
      }

      // 情况4：匹配成功，记录结果
      if (cnt == wordCount) {
        res[(*returnSize)++] = left;
      }
    }

    hashMapFree(window, false); // window表是堆key，需要释放
  }

  hashMapFree(base, true); // base表是原key，不释放
  // 缩容到实际大小
  res = (int *)realloc(res, sizeof(int) * (*returnSize));
  return res;
}

// @lc code=end

