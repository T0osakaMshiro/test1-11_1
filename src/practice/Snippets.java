package practice;

/**
 * Snippets —— 我的 Java API 速查表
 *
 * 用法：每次查完、每次踩坑，就在下面加一行。
 * 规则：只收「我真写过的 / 我真错过的」，不收网上抄的整段代码。
 *       一个月后，这个文件比搜索引擎快。
 *
 * 更新记录
 *   2026-11-08  初版（W1 复盘时建立，收的是第一周问过和错过的）
 *   2026-11-17  增补 W2–W3：lambda/Stream、Path/IO、DP 五条、本周实踩的坑
 *
 * 位置：src/practice/Snippets.java
 */
public class Snippets {

    // ============================================================
    // 一、字符串（2026-11-21 补全）
    // ============================================================
    // ---- 基础 ----
    // "abc".toCharArray()      String → char[]
    // new String(charArr)      char[] → String
    // s.charAt(i)              取第 i 个字符（返回 char）
    // s.length()               长度 —— 注意有括号！数组是 arr.length（无括号）
    // s.substring(a, b)        [a, b) 左闭右开
    // s.substring(a)           从 a 到末尾
    // s.isEmpty() / s.isBlank() 空串 / 只有空白（isBlank 是 Java 11+）
    // s.equals("abc")          比较内容 —— 不能用 ==
    // s.equalsIgnoreCase("ABC")
    // s.compareTo("abc")       字典序比较，返回负数/0/正数
    //
    // ---- 查找（★ 全靠这些，别再手写逐字符比较）----
    // s.startsWith("ab")       是否以它开头   ← 14 题就是用这个省的
    // s.startsWith("ab", 2)    从下标 2 开始判断是否以 "ab" 开头
    // s.endsWith("ab")
    // s.contains("mid")        是否包含子串
    // s.indexOf("a")           首次出现下标，没有返回 -1
    // s.indexOf("a", 3)        从下标 3 开始找
    // s.lastIndexOf("a")
    //
    // ---- 修改（都返回新串，不改原串）----
    // s.trim()                 去首尾空白
    // s.replace('a', 'b')      换字符（全部）
    // s.replaceAll("\\s+", "") 正则替换，去所有空白
    // s.split("\\s+")          按空白拆成 String[]
    // s.toUpperCase() / s.toLowerCase()
    // s.repeat(3)              Java 11+，"ab" → "ababab"
    // String.join(",", list)   拼接
    //
    // ---- StringBuilder（循环里拼字符串必用，别用 +=）----
    // StringBuilder sb = new StringBuilder();
    // sb.append(x) / sb.insert(0, x) / sb.reverse() / sb.deleteCharAt(i)
    // sb.length() / sb.charAt(i) / sb.toString()
    //
    // ---- 字符 <-> 数字 ----
    // c - '0'                  char 数字转 int：'1' - '0' = 1
    // (char) ('0' + d)         int 0~9 转 char
    // Character.isDigit(c) / isLetter(c) / toLowerCase(c)

    // ============================================================
    // 二、数组
    // ============================================================
    // int[] a = new int[n];    默认全 0
    // a.length                 长度 —— 无括号
    // a.clone()                复制（力扣里要改数组，先 clone，别污染输入）
    // Arrays.toString(a)       调试用，输出 "[1, 2, 3]" —— 带括号逗号，不能当结果返回
    // Arrays.sort(a)           升序排（原地改）
    // int[][] m = new int[r][c];   m.length = 行数，m[0].length = 列数

    // ============================================================
    // 三、集合（全套基本操作 —— 2026-11-20 补全）
    // ============================================================

    // ---------- 3.1 List（ArrayList）----------
    // List<Integer> list = new ArrayList<>();
    // List<Integer> list = new ArrayList<>(Arrays.asList(1,2,3));   // 带初值
    // list.add(v)              追加到末尾
    // list.add(i, v)           插到下标 i，后面整体后移
    // list.get(i)              取值 —— 返回的是「值」，不能写 list.get(i) = x
    // list.set(i, v)           改第 i 个 —— 参数顺序：位置在前，值在后
    // list.size()              长度 —— 有括号
    // list.isEmpty()           是否空
    // list.contains(v)         是否包含（O(n)）
    // list.indexOf(v)          第一次出现的下标，没有返回 -1
    // list.lastIndexOf(v)
    // list.remove(int i)       ⚠️ 删下标（List<Integer> 里写 remove(1) 删的是下标 1）
    // list.remove(Integer.valueOf(v))   ⚠️ 删「值」必须装箱，否则按下标删
    // list.removeIf(x -> x % 2 == 0)    按条件删
    // list.clear()

    // list.subList(a, b)       子列表 [a,b) —— 是视图，改它会改原 list
    // Collections.sort(list)            升序
    // list.sort((a, b) -> b - a)        自定义降序
    // Collections.reverse(list) / Collections.max(list) / Collections.min(list)
    // 遍历三种：for (int x : list) ／ for (int i=0;i<list.size();i++) ／ list.forEach(x -> ...)

    // ---------- 3.2 Map（HashMap）----------
    // Map<String,Integer> map = new HashMap<>();         无序
    // Map<String,Integer> map = new LinkedHashMap<>();   保留插入顺序
    // Map<String,Integer> map = new TreeMap<>();         按 key 排序
    //
    // 存：map.put(k, v)              覆盖式插入
    //     map.putIfAbsent(k, v)     不存在才插
    // 取：map.get(k)                没有返回 null
    //     map.getOrDefault(k, 0)    没有返回默认值（计数必用）
    // ★判存在：map.containsKey(k)   ← 唯一正确的方法
    //     map.containsValue(v)      存在性判断 O(n)，少用
    // 删：map.remove(k)             返回被删的值，没有返回 null
    //     map.remove(k, v)          键值都对上才删，返回 boolean
    //     map.clear()
    // 其它：map.size() / map.isEmpty() / map.keySet() / map.values() / map.entrySet()
    // 合并/计数：map.merge(k, 1, Integer::sum)
    //           map.computeIfAbsent(k, x -> new ArrayList<>()).add(v)
    //           map.compute(k, (key, old) -> old == null ? 1 : old + 1)
    //           map.computeIfPresent(k, (key, old) -> old + 1)
    // 遍历：for (Map.Entry<K,V> e : map.entrySet()) { e.getKey(); e.getValue(); }
    //       for (K k : map.keySet()) { map.get(k); }
    //       map.forEach((k, v) -> ...);
    //
    // ⚠️ 判存在绝不能用 get(k)==0、get(k)==-1 —— 0 和 -1 都可能是合法值
    //    （380 就是栽在这：下标 0 和「不存在」分不开）

    // ---------- 3.3 Set（HashSet）----------
    // Set<Character> seen = new HashSet<>();      // 无序
    // Set<Integer> s = new LinkedHashSet<>();     // 保留插入顺序
    // Set<Integer> s = new TreeSet<>();           // 自动排序
    // s.add(v)                 返回 boolean —— 已存在则返回 false（去重靠这个判断）
    // s.remove(v)              返回 boolean
    // s.contains(v)            判存在，O(1)
    // s.size() / s.isEmpty() / s.clear()
    // s.addAll(other) / s.retainAll(other)（交集）/ s.removeAll(other)（差集）
    // for (int x : s) / s.forEach(x -> ...)

    // ---------- 3.4 Queue / Deque / PriorityQueue ----------
    // Queue<Integer> q = new LinkedList<>();  或 new ArrayDeque<>();
    // q.offer(x)   入队尾（不抛异常）
    // q.poll()     出队头，空则返回 null
    // q.peek()     看队头不删，空则 null
    // q.size() / q.isEmpty()
    //
    // Deque 当栈用：
    // Deque<Integer> st = new ArrayDeque<>();
    // st.push(x) / st.pop() / st.peek()
    //
    // 优先队列（默认小顶堆）：
    // PriorityQueue<Integer> pq = new PriorityQueue<>();
    // PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a,b) -> b - a);   // 大顶堆
    // pq.offer(x) / pq.poll() / pq.peek()

    // ---------- 3.5 取值方式对照表（防止「只会一种」）----------
    // 数组      arr[i]             长度 arr.length（无括号）
    // 字符串    s.charAt(i)        长度 s.length()（有括号）
    // List      list.get(i)        长度 list.size()
    // Map       map.get(k) / map.getOrDefault(k, 默认值) / map.containsKey(k)
    // Set       set.contains(v)（Set 没有「按下标取」）
    // 数组转 List：Arrays.asList(arr)（定长，不能 add）
    // List 转数组：list.toArray(new Integer[0])


    // ============================================================
    // 四、排序与比较器
    // ============================================================
    // list.sort((a, b) -> b - a);      降序 —— a、b 是「元素本身」，不是下标
    // Integer.compare(x, y)            比较两个数，避免减法溢出
    //
    // Comparator 返回值：负 = a 在前；正 = b 在前；0 = 平
    //
    // 多关键字（次数降序，同次数按字符升序）：
    //   list.sort((a, b) -> {
    //       int va = a.getValue(), vb = b.getValue();
    //       if (va != vb) return vb - va;
    //       return a.getKey().compareTo(b.getKey());
    //   });

    // ============================================================
    // 五、循环三查（第一周的错全在这）
    // ============================================================
    // 写完每个 for 之前，念三遍：
    //   ① 起始：i 从几开始？
    //   ② 终止：到几停？
    //   ③ 步长：每次加几？
    //
    // 实战踩坑清单：
    //   66        i++      应为 i--              无穷循环 + 数组越界
    //   66        > 10     应为 == 10            边界写成开区间
    //   67        i <= max 应为 i < max          多跑一轮
    //   67        min+1    应为 min              跳过一个
    //   CharCount maxIndex = 0 应为 = i          已排好的前缀不能再动
    //   CharCount 内层 j = 0   应为 j = i+1      同上

    // ============================================================
    // 六、提交前先自己列 3 个边界用例
    // ============================================================
    // 空       []        ""        长度 0
    // 单元素   [1]       "a"
    // 全相同   [9,9,9]   "aaaa"
    // 全 9 / 全满 / 全 0
    //
    // 二分中点写 mid = lo + (hi - lo) / 2 （防溢出，习惯就好）

    // ============================================================
    // 七、套路片段（26 / 27 / 1480 都是这一类）
    // ============================================================
    // 快慢指针（原地删除 / 去重）：
    //   int slow = 0;
    //   for (int fast = 0; fast < n; fast++) {
    //       if (满足保留条件) { nums[slow] = nums[fast]; slow++; }
    //   }
    //   return slow;        ← 返回的是「个数」，不是下标
    //
    // 前缀和：
    //   res[0] = nums[0];
    //   for (int i = 1; i < n; i++) res[i] = res[i - 1] + nums[i];

    // ============================================================
    // 八、Java 特有的坑
    // ============================================================
    // ① Character / Integer 混着用比较运算符，会「静默通过」：
    //    list.get(j).getKey() < list.get(i).getValue()
    //    char 会自动升成 int，编译不报错，但比的是 ASCII 码 vs 数值，意思全错。
    // ② Integer 不能用 == 比较（超过 127 就不相等），用 .equals()。
    // ③ 长度三种写法别混：
    //    数组       arr.length      （无括号）
    //    字符串     s.length()      （有括号）
    //    集合       list.size()     （有括号）
    // ④ 自动拆箱：list.get(i) + 1 可以（拆成 int 算），
    //    但 list.get(i) += 1 不行（get 返回的是值不是格子）。

    // ============================================================
    // 九、Math 与数组求最值
    // ============================================================
    // Math.max(a, b)           只有两个参数！没有 max(a,b,c)
    // Math.max(a, Math.max(b, c))   三个值就嵌套
    // 数组没现成 max：
    //   int m = nums[0];
    //   for (int x : nums) m = Math.max(m, x);
    //   或 Arrays.stream(nums).max().getAsInt()

    // ============================================================
    // 十、lambda 与 Stream（写文件工具时被问爆的一块）
    // ============================================================
    // 三种接口，按「参数几个、有没有返回值」判断，名字不用背：
    //   forEach(Consumer)  →  void accept(T)   收到就做，不能返回值
    //   filter(Predicate)  →  boolean test(T)  要不要（true 放行）
    //   map(Function)      →  R apply(T)       变成什么，返回值成为下游元素
    //
    // 单条语句可省 {} 和 return；多条必须 {}，一旦用了 {} 有返回值就必须写 return
    // lambda 只能引用 effectively final 的局部变量（count 在 try 外声明）
    // 方法引用 Files::isRegularFile  等价于  p -> Files.isRegularFile(p)
    // Stream 是惰性的：没有 forEach/collect 这类终止操作，前面什么都不做
    // Stream 实现了 AutoCloseable → try (Stream<Path> s = Files.walk(dir)) { }
    //
    // 链子形状：数据源 → map/filter（加工、筛选）→ forEach/collect（出口）

    // ============================================================
    // 十一、Path / Files / IO
    // ============================================================
    // Path.of("D:\\CODE\\...")       路径分隔符写 \\（单 \ 会把后面字符转义）
    // Files.walk(dir)                递归整棵树，返回 Stream<Path>
    // Files.isRegularFile(p)         过滤掉目录，只留普通文件
    // Files.exists(p)                先判存在，再遍历
    // p.getFileName()                返回 Path，不是 String → 要 .toString()
    // p.toFile().length()            拿字节数；Files.size(p) 会抛 IOException，lambda 里不好接
    // Path 是接口，不能 new，由 JDK 在 Files.walk 时生成
    //
    // 异常读法（判断快）：
    //   NoSuchFileException   → 流还没开始跑，路径本身错了
    //   UncheckedIOException  → 流跑到一半失败，某个文件读不了
    // try-with-resources 就是 finally 的替代品（SafeDivide 那个 finally 的进化版）

    // ============================================================
    // 十二、集合补充（这周新用到的）
    // ============================================================
    // map.merge(k, 1, Integer::sum)          计数一行搞定（没有就 1，有就加）
    // map.computeIfAbsent(k, x -> new ArrayList<>()).add(v)
    // new ArrayList<>(map.entrySet())        直接复制成 List（构造器吃 Collection）
    // Map.Entry：e.getKey() / e.getValue()，它本身不是数字，不能直接相减
    //
    // ---- 380 现场踩的五个坑（Map 基础操作）----
    // 判存在只能用 map.containsKey(k)
    //   ❌ getOrDefault(k, 0) == 0 —— 0 是合法下标，和「不存在」分不开
    //   （同理：任何拿 0 / -1 / "" 当「没找到」标记的写法，先问一句「这值本身合法吗」）
    // list.set(下标, 新值) —— 参数顺序：位置在前，值在后
    // map.remove(key) 的 key 是「元素值」，不是「数组下标」
    // 数组和 Map 要同步：删尾时数组少一个，map 里对应的键也必须删，否则 containsKey 说谎
    // 官方示例能过 ≠ 对：本例 remove(1) 走的是「不是最后一个」分支，
    //   「删最后一个元素」那条路径根本没被覆盖 → 每道题自己补一条最边上的用例

    // ============================================================
    // 十三、DP 五条（121 / 198 / 122 换来的）
    // ============================================================
    // 1. 先写一句 dp[i] 的中文定义，再落笔（「前 i 间房能偷的最大值」）
    // 2. 边界：dp[0] 是什么？空集算不算合法状态？（用「前 i 个」就长度 n+1）
    // 3. 状态机写法：dp[i][0] 空仓 / dp[i][1] 满仓（或 不偷 / 偷）
    //    ——初始化两列别写反，写反会「允许相邻」，结果偏大
    // 4. 返回往往是 dp[n-1][0]（最后必须空仓），不是 dp[n][...]
    // 5. 二维只用到上一行 → 可以压成两个变量（O(n) → O(1)）
    //
    // 暴力 → DP 就一句话：把内层「从头再算一遍」换成「查上一格」。

    // ============================================================
    // 十四、W2–W3 实踩的坑（按题号）
    // ============================================================
    // 121   min[i] 定义成「前 i 天最低」却配 j > i → 第 i 天永远当不了买入日
    //       改成「截至今天最低」，并且 先算利润 再并入今天
    // 80    count 的语义（已写入下标 / 待写位置）同时决定比较式、自增位置、返回值
    //       ——三处必须一起改，只改一处就是 1/7
    // 122   list.sort 要两个参数 (a, b)；只声明一个必然编译错
    //       状态机版和贪心版都对，对拍 20000 组随机用例验证过
    // 通用  main 里别把「会修改入参」的方法调两次（arr 已经变了，第二次算的是脏数据）
    // 通用  变量定义域 vs 遍历范围差一格 —— 这周出现 3 次，是最贵的错误类别

    // ============================================================
    // 十五、PriorityQueue（堆）—— 12/6 首次接触
    // ============================================================
    // 定义（默认小顶堆）
    //   PriorityQueue<Integer> min = new PriorityQueue<>();
    //   PriorityQueue<Integer> max = new PriorityQueue<>(Comparator.reverseOrder());
    //
    // 四件套
    //   offer(x)  入堆      O(log n)
    //   peek()    看堆顶    O(1)
    //   poll()    弹堆顶    O(log n)（空堆返回 null）
    //   size() / isEmpty()
    //
    // 坑1  for (int v : pq) 遍历出来【不是有序的】，只有堆顶确定
    // 坑2  空堆 poll() 返回 null，拆箱会 NPE → 先 isEmpty()
    // 坑3  (a, b) -> b - a 在极值会溢出 → 用 Comparator.reverseOrder() 或 Integer.compare(b, a)
    // 用途  第 K 大：维护大小 k 的小顶堆，堆顶就是第 k 大（215）

    // ============================================================
    // 十六、Deque（栈 / 队列都用 ArrayDeque，别用 Stack / LinkedList）
    // ============================================================
    // 当栈（LIFO）—— 头部进、头部出
    //   Deque<Character> st = new ArrayDeque<>();
    //   push(x) / pop() / peek() / isEmpty()
    //
    // 当队列（FIFO）—— 尾部进、头部出
    //   Deque<Integer> q = new ArrayDeque<>();
    //   offer(x) / poll() / peek() / isEmpty()
    //
    // 坑1  pop() 空栈抛 NoSuchElementException，而 poll() 空队列返回 null —— 两个不一样！
    // 坑2  ArrayDeque 不允许 null 元素，push(null) 直接 NPE
    // 坑3  Queue<int[]> 存二维坐标：offer(new int[]{r, c})；取出 int[] p = q.poll()
    // 用途  20 有效括号 / 102 层序遍历 / 200 岛屿 BFS / 94 中序迭代

    // ============================================================
    // 十七、二叉树（12/7–12/8 一次打通）
    // ============================================================
    // 节点：class TreeNode { int val; TreeNode left, right; }（提成顶层类，本地与平台一致）
    //
    // 遍历三件套 —— 只差 visit 放在哪
    //   前序 根→左→右（visit / left / right）
    //   中序 左→根→右（left / visit / right）
    //   后序 左→右→根（left / right / visit）
    //
    // 递归三件套（比背遍历顺序重要）
    //   终止：节点为 null —— 注意不是「列表为空」
    //   拆：  左子树 + 右子树
    //   合：  合并运算随题变 —— addAll（102）/ max+1（104）/ 交换（226）/ &&（100）
    //
    // 选形状的判据：输出是什么，决定怎么拆
    //   输出「每层一个 list」     → 必须逐层（102）
    //   输出「一个数」            → 子树递归，max 一合就完（104，三行）
    //   输出「整棵子树的所有值」  → 小心 O(n²)（94 链状树），改容器式或迭代
    //
    // 两种范式
    //   返回值式：List<List<Integer>> f(层)          每个调用返回自己的答案，父调用拼
    //   容器式  ：void f(层, List out)              往调用者给的容器里写（相当于 C 的指针 out 参数）
    //
    // 坑1  getNode(s); 单独一行 = 返回值被丢弃 = 白调（纯函数必须接住）
    // 坑2  if (root == null) 判的是【节点】；判【这一层为空】要用 isEmpty()
    // 坑3  集合表示「没有更多」要返回空集合，不要返回 null（null 没法 addAll）
    // 坑4  节点定义塞在某一题里 → 下一题复制出两套不兼容的类型（Lc0102.TreeNode ≠ Lc0104.TreeNode）

    // ============================================================
    // 十八、参数判空与异常（12/3、12/7 各栽一次）
    // ============================================================
    //   Objects.requireNonNull(obj, "obj 不能为 null");    // 抛 NPE
    //   throw new IllegalArgumentException("参数不合法");  // 抛 IAE
    //
    // 坑  别写 if (obj != null) { requireNonNull(obj); }
    //     —— 条件正好是「合法情况」，等于没检查（空转守卫）
    //
    // 判据  集合的「空」用空集合表示，不用 null
    //      返回值只装「正常结果」，错误走异常
}
