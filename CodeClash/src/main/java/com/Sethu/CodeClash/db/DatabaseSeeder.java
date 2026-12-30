package com.Sethu.CodeClash.db;

import com.Sethu.CodeClash.models.Questions;
import com.Sethu.CodeClash.models.TestCase;
import com.Sethu.CodeClash.Services.QuestionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Database seeder for DSA questions and test cases.
 * Run this to populate the database with 40 questions and their test cases.
 * Questions include:
 * - 8 EASY questions (8-10 test cases each)
 * - 15 MEDIUM questions (12-15 test cases each)
 * - 17 HARD questions (15-20 test cases each)
 */
@Component
public class DatabaseSeeder implements CommandLineRunner {

    private final QuestionService questionService;
    private static final Logger logger = LoggerFactory.getLogger(DatabaseSeeder.class);

    public DatabaseSeeder(QuestionService questionService) {
        this.questionService = questionService;
    }

    @Override
    public void run(String... args) {
        try {
            // Check if data already exists
            List<Questions> existing = questionService.getQuestionsByDifficulty(Questions.Difficulty.EASY);
            if (existing != null && !existing.isEmpty()) {
                System.out.println("Database already seeded. Skipping.");
                return;
            }

            System.out.println("Seeding database with DSA questions...");
            seedEasyQuestions();
            seedMediumQuestions();
            seedHardQuestions();
            System.out.println("Database seeding complete!");
        } catch (Exception e) {
            // Don't crash the application if database is not available
            // This allows the app to start even without DB (e.g., for testing or when DB is starting up)
            logger.warn("Database seeding skipped - database may not be available yet: {}", e.getMessage());
            logger.debug("Full exception:", e);
        }
    }

    private void seedEasyQuestions() {
        // 1. Two Sum
        questionService.createQuestionWithTestCases(
            "Two Sum",
            "Given an array of integers nums and an integer target, return indices of the two numbers such that they add up to target. You may assume that each input would have exactly one solution, and you may not use the same element twice.",
            Questions.Difficulty.EASY,
            List.of(
                new QuestionService.TestCaseInput("[2,7,11,15]\n9", "[0,1]"),
                new QuestionService.TestCaseInput("[3,2,4]\n6", "[1,2]"),
                new QuestionService.TestCaseInput("[3,3]\n6", "[0,1]"),
                new QuestionService.TestCaseInput("[1,2,3,4,5]\n9", "[3,4]"),
                new QuestionService.TestCaseInput("[-3,4,3,90]\n0", "[0,2]"),
                new QuestionService.TestCaseInput("[0,4,3,0]\n0", "[0,3]"),
                new QuestionService.TestCaseInput("[1,5,3,7,9]\n12", "[2,4]"),
                new QuestionService.TestCaseInput("[10,20,30,40,50]\n70", "[2,3]")
            )
        );

        // 2. Valid Parentheses
        questionService.createQuestionWithTestCases(
            "Valid Parentheses",
            "Given a string s containing just the characters '(', ')', '{', '}', '[' and ']', determine if the input string is valid.",
            Questions.Difficulty.EASY,
            List.of(
                new QuestionService.TestCaseInput("()", "true"),
                new QuestionService.TestCaseInput("()[]{}", "true"),
                new QuestionService.TestCaseInput("(]", "false"),
                new QuestionService.TestCaseInput("([)]", "false"),
                new QuestionService.TestCaseInput("{[]}", "true"),
                new QuestionService.TestCaseInput("", "true"),
                new QuestionService.TestCaseInput("(((", "false"),
                new QuestionService.TestCaseInput("]]}", "false"),
                new QuestionService.TestCaseInput("({[]})", "true"),
                new QuestionService.TestCaseInput("([{}])", "true")
            )
        );

        // 3. Merge Two Sorted Lists
        questionService.createQuestionWithTestCases(
            "Merge Two Sorted Lists",
            "You are given the heads of two sorted linked lists list1 and list2. Merge the two lists in a one sorted list.",
            Questions.Difficulty.EASY,
            List.of(
                new QuestionService.TestCaseInput("[1,2,4]\n[1,3,4]", "[1,1,2,3,4,4]"),
                new QuestionService.TestCaseInput("[]\n[]", "[]"),
                new QuestionService.TestCaseInput("[]\n[0]", "[0]"),
                new QuestionService.TestCaseInput("[1,3,5]\n[2,4,6]", "[1,2,3,4,5,6]"),
                new QuestionService.TestCaseInput("[1]\n[2]", "[1,2]"),
                new QuestionService.TestCaseInput("[2]\n[1]", "[1,2]"),
                new QuestionService.TestCaseInput("[1,1,1]\n[1,1,1]", "[1,1,1,1,1,1]"),
                new QuestionService.TestCaseInput("[5]\n[1,2,3,4]", "[1,2,3,4,5]")
            )
        );

        // 4. Maximum Subarray
        questionService.createQuestionWithTestCases(
            "Maximum Subarray",
            "Given an integer array nums, find the subarray with the largest sum, and return its sum.",
            Questions.Difficulty.EASY,
            List.of(
                new QuestionService.TestCaseInput("[-2,1,-3,4,-1,2,1,-5,4]", "6"),
                new QuestionService.TestCaseInput("[1]", "1"),
                new QuestionService.TestCaseInput("[5,4,-1,7,8]", "23"),
                new QuestionService.TestCaseInput("[-1]", "-1"),
                new QuestionService.TestCaseInput("[-2,-1]", "-1"),
                new QuestionService.TestCaseInput("[1,2,3,4,5]", "15"),
                new QuestionService.TestCaseInput("[-2,-3,-1]", "-1"),
                new QuestionService.TestCaseInput("[0,0,0]", "0"),
                new QuestionService.TestCaseInput("[-1,0,-2]", "0")
            )
        );

        // 5. Contains Duplicate
        questionService.createQuestionWithTestCases(
            "Contains Duplicate",
            "Given an integer array nums, return true if any value appears at least twice in the array.",
            Questions.Difficulty.EASY,
            List.of(
                new QuestionService.TestCaseInput("[1,2,3,1]", "true"),
                new QuestionService.TestCaseInput("[1,2,3,4]", "false"),
                new QuestionService.TestCaseInput("[1,1,1,3,3,4,3,2,4,2]", "true"),
                new QuestionService.TestCaseInput("[]", "false"),
                new QuestionService.TestCaseInput("[1]", "false"),
                new QuestionService.TestCaseInput("[1,2]", "false"),
                new QuestionService.TestCaseInput("[1,2,3,4,5,1]", "true"),
                new QuestionService.TestCaseInput("[-1,-1]", "true"),
                new QuestionService.TestCaseInput("[0,0]", "true")
            )
        );

        // 6. Single Number
        questionService.createQuestionWithTestCases(
            "Single Number",
            "Given a non-empty array of integers nums, every element appears twice except for one. Find that single one.",
            Questions.Difficulty.EASY,
            List.of(
                new QuestionService.TestCaseInput("[2,2,1]", "1"),
                new QuestionService.TestCaseInput("[4,1,2,1,2]", "4"),
                new QuestionService.TestCaseInput("[1]", "1"),
                new QuestionService.TestCaseInput("[1,1,2]", "2"),
                new QuestionService.TestCaseInput("[3,3,4]", "4"),
                new QuestionService.TestCaseInput("[0,1,0]", "1"),
                new QuestionService.TestCaseInput("[-1,-1,2]", "2"),
                new QuestionService.TestCaseInput("[7,7,8,8,9]", "9")
            )
        );

        // 7. Best Time to Buy and Sell Stock
        questionService.createQuestionWithTestCases(
            "Best Time to Buy and Sell Stock",
            "You are given an array prices where prices[i] is the price of a given stock on the ith day. Maximize your profit by choosing a single day to buy and a different day in the future to sell.",
            Questions.Difficulty.EASY,
            List.of(
                new QuestionService.TestCaseInput("[7,1,5,3,6,4]", "5"),
                new QuestionService.TestCaseInput("[7,6,4,3,1]", "0"),
                new QuestionService.TestCaseInput("[2,4,1]", "2"),
                new QuestionService.TestCaseInput("[3,2,6,5,0,3]", "4"),
                new QuestionService.TestCaseInput("[1]", "0"),
                new QuestionService.TestCaseInput("[1,2]", "1"),
                new QuestionService.TestCaseInput("[2,1]", "0"),
                new QuestionService.TestCaseInput("[1,2,3,4,5]", "4"),
                new QuestionService.TestCaseInput("[5,4,3,2,1]", "0"),
                new QuestionService.TestCaseInput("[7,1,5,3,6,4,10,2]", "9")
            )
        );

        // 8. Valid Anagram
        questionService.createQuestionWithTestCases(
            "Valid Anagram",
            "Given two strings s and t, return true if t is an anagram of s.",
            Questions.Difficulty.EASY,
            List.of(
                new QuestionService.TestCaseInput("anagram\nnagaram", "true"),
                new QuestionService.TestCaseInput("rat\ncar", "false"),
                new QuestionService.TestCaseInput("\n", "true"),
                new QuestionService.TestCaseInput("a\nb", "false"),
                new QuestionService.TestCaseInput("a\na", "true"),
                new QuestionService.TestCaseInput("listen\nsilent", "true"),
                new QuestionService.TestCaseInput("hello\nworld", "false"),
                new QuestionService.TestCaseInput("aab\nbba", "false"),
                new QuestionService.TestCaseInput("abc\ncba", "true")
            )
        );

        // 9. Climbing Stairs
        questionService.createQuestionWithTestCases(
            "Climbing Stairs",
            "You are climbing a staircase. It takes n steps to reach the top. Each time you can either climb 1 or 2 steps. In how many distinct ways can you climb to the top?",
            Questions.Difficulty.EASY,
            List.of(
                new QuestionService.TestCaseInput("2", "2"),
                new QuestionService.TestCaseInput("3", "3"),
                new QuestionService.TestCaseInput("1", "1"),
                new QuestionService.TestCaseInput("4", "5"),
                new QuestionService.TestCaseInput("5", "8"),
                new QuestionService.TestCaseInput("6", "13"),
                new QuestionService.TestCaseInput("10", "89"),
                new QuestionService.TestCaseInput("0", "1")
            )
        );

        System.out.println("Seeded 9 EASY questions");
    }

    private void seedMediumQuestions() {
        // 10. Longest Substring Without Repeating Characters
        questionService.createQuestionWithTestCases(
            "Longest Substring Without Repeating Characters",
            "Given a string s, find the length of the longest substring without repeating characters.",
            Questions.Difficulty.MEDIUM,
            List.of(
                new QuestionService.TestCaseInput("abcabcbb", "3"),
                new QuestionService.TestCaseInput("bbbbb", "1"),
                new QuestionService.TestCaseInput("pwwkew", "3"),
                new QuestionService.TestCaseInput("", "0"),
                new QuestionService.TestCaseInput(" ", "1"),
                new QuestionService.TestCaseInput("au", "2"),
                new QuestionService.TestCaseInput("dvdf", "3"),
                new QuestionService.TestCaseInput("abcdefg", "7"),
                new QuestionService.TestCaseInput("abba", "2"),
                new QuestionService.TestCaseInput("tmmzuxt", "5"),
                new QuestionService.TestCaseInput("aaaaa", "1"),
                new QuestionService.TestCaseInput("abac", "3"),
                new QuestionService.TestCaseInput("abcabcabc", "3"),
                new QuestionService.TestCaseInput("xyzxyz", "3"),
                new QuestionService.TestCaseInput("a", "1")
            )
        );

        // 11. Add Two Numbers
        questionService.createQuestionWithTestCases(
            "Add Two Numbers",
            "You are given two non-empty linked lists representing two non-negative integers. The digits are stored in reverse order. Add the two numbers and return the sum as a linked list.",
            Questions.Difficulty.MEDIUM,
            List.of(
                new QuestionService.TestCaseInput("[2,4,3]\n[5,6,4]", "[7,0,8]"),
                new QuestionService.TestCaseInput("[0]\n[0]", "[0]"),
                new QuestionService.TestCaseInput("[9,9,9,9,9,9,9]\n[9,9,9,9]", "[8,9,9,9,0,0,0,1]"),
                new QuestionService.TestCaseInput("[1]\n[9,9]", "[0,0,1]"),
                new QuestionService.TestCaseInput("[5]\n[5]", "[0,1]"),
                new QuestionService.TestCaseInput("[2,4,9]\n[5,6,4,9]", "[7,0,4,0,1]"),
                new QuestionService.TestCaseInput("[1,8]\n[0]", "[1,8]"),
                new QuestionService.TestCaseInput("[9]\n[9,9,9,9,9,9,9,9,9]", "[8,0,0,0,0,0,0,0,0,1]"),
                new QuestionService.TestCaseInput("[3,7]\n[9,2]", "[2,0,1]"),
                new QuestionService.TestCaseInput("[1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1]\n[5,6,4]", "[6,6,4,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1]"),
                new QuestionService.TestCaseInput("[1,2,3]\n[4,5,6]", "[5,7,9]"),
                new QuestionService.TestCaseInput("[9,9,9]\n[1]", "[0,0,0,1]"),
                new QuestionService.TestCaseInput("[5,5]\n[5,5]", "[0,1,1]"),
                new QuestionService.TestCaseInput("[1,9,9]\n[1]", "[2,9,9]")
            )
        );

        // 12. Longest Palindromic Substring
        questionService.createQuestionWithTestCases(
            "Longest Palindromic Substring",
            "Given a string s, return the longest palindromic substring in s.",
            Questions.Difficulty.MEDIUM,
            List.of(
                new QuestionService.TestCaseInput("babad", "bab"),
                new QuestionService.TestCaseInput("cbbd", "bb"),
                new QuestionService.TestCaseInput("a", "a"),
                new QuestionService.TestCaseInput("ac", "a"),
                new QuestionService.TestCaseInput("aaaa", "aaaa"),
                new QuestionService.TestCaseInput("abcba", "abcba"),
                new QuestionService.TestCaseInput("abacdfgdcaba", "aba"),
                new QuestionService.TestCaseInput("forgeeksskeegfor", "geeksskeeg"),
                new QuestionService.TestCaseInput("ababab", "ababa"),
                new QuestionService.TestCaseInput("abc", "a"),
                new QuestionService.TestCaseInput("ccc", "ccc"),
                new QuestionService.TestCaseInput("abb", "bb"),
                new QuestionService.TestCaseInput("xaabacxcabaaxcabaax", "xaabacxcabaax"),
                new QuestionService.TestCaseInput("xabaxabax", "xabaxabax")
            )
        );

        // 13. 3Sum
        questionService.createQuestionWithTestCases(
            "3Sum",
            "Given an integer array nums, return all the triplets [nums[i], nums[j], nums[k]] such that i != j, i != k, and j != k, and nums[i] + nums[j] + nums[k] == 0.",
            Questions.Difficulty.MEDIUM,
            List.of(
                new QuestionService.TestCaseInput("[-1,0,1,2,-1,-4]", "[[-1,-1,2],[-1,0,1]]"),
                new QuestionService.TestCaseInput("[]", "[]"),
                new QuestionService.TestCaseInput("[0]", "[]"),
                new QuestionService.TestCaseInput("[0,0,0]", "[[0,0,0]]"),
                new QuestionService.TestCaseInput("[0,0,0,0]", "[[0,0,0]]"),
                new QuestionService.TestCaseInput("[-2,0,1,1,2]", "[[-2,0,2],[-2,1,1]]"),
                new QuestionService.TestCaseInput("[-4,-2,-2,-2,0,1,2,2,2,3,3,4,4,6,6]", "[[-4,-2,6],[-4,0,4],[-4,1,3],[-4,2,2],[-2,-2,4],[-2,0,2]]"),
                new QuestionService.TestCaseInput("[-1,0,1,0]", "[[-1,0,1],[0,0,0]]"),
                new QuestionService.TestCaseInput("[1,2,-2,-1]", "[]"),
                new QuestionService.TestCaseInput("[-10,10,0]", "[[-10,0,10]]"),
                new QuestionService.TestCaseInput("[-1,0,1,2,-1,-4,-2,-3,3,0,4]", "[[-4,0,4],[-4,1,3],[-3,-1,4],[-3,0,3],[-3,1,2],[-2,-1,3],[-2,0,2],[-1,-1,2],[-1,0,1],[0,0,0]]"),
                new QuestionService.TestCaseInput("[-5,0,5,10,-10,0]", "[[-10,0,10],[-5,-5,10],[-5,0,5],[0,0,0]]"),
                new QuestionService.TestCaseInput("[0,0,0,0,0]", "[[0,0,0]]"),
                new QuestionService.TestCaseInput("[-2,0,0,2,2]", "[[-2,0,2]]")
            )
        );

        // 14. Container With Most Water
        questionService.createQuestionWithTestCases(
            "Container With Most Water",
            "You are given an integer array height of length n. Find two lines that together with the x-axis form a container, such that the container contains the most water.",
            Questions.Difficulty.MEDIUM,
            List.of(
                new QuestionService.TestCaseInput("[1,8,6,2,5,4,8,3,7]", "49"),
                new QuestionService.TestCaseInput("[1,1]", "1"),
                new QuestionService.TestCaseInput("[4,3,2,1,4]", "16"),
                new QuestionService.TestCaseInput("[1,2,1]", "2"),
                new QuestionService.TestCaseInput("[1,2,4,3]", "4"),
                new QuestionService.TestCaseInput("[1,3,2,5,25,24,5]", "24"),
                new QuestionService.TestCaseInput("[1,8,100,2,100,4,8,3,7]", "400"),
                new QuestionService.TestCaseInput("[2,3,4,5,18,17,6]", "17"),
                new QuestionService.TestCaseInput("[1,2,3,4,5]", "4"),
                new QuestionService.TestCaseInput("[5,4,3,2,1]", "4"),
                new QuestionService.TestCaseInput("[1]", "0"),
                new QuestionService.TestCaseInput("[1, 10000]", "1"),
                new QuestionService.TestCaseInput("[10,9,8,7,6,5,4,3,2,1]", "25"),
                new QuestionService.TestCaseInput("[1,2,3,4,5,6,7,8,9,10]", "25")
            )
        );

        // 15. Letter Combinations of a Phone Number
        questionService.createQuestionWithTestCases(
            "Letter Combinations of a Phone Number",
            "Given a string containing digits from 2-9 inclusive, return all possible letter combinations that the number could represent.",
            Questions.Difficulty.MEDIUM,
            List.of(
                new QuestionService.TestCaseInput("23", "[\"ad\",\"ae\",\"af\",\"bd\",\"be\",\"bf\",\"cd\",\"ce\",\"cf\"]"),
                new QuestionService.TestCaseInput("", "[]"),
                new QuestionService.TestCaseInput("2", "[\"a\",\"b\",\"c\"]"),
                new QuestionService.TestCaseInput("234", "[\"adg\",\"adh\",\"adi\",\"aeg\",\"aeh\",\"aei\",\"afg\",\"afh\",\"afi\",\"bdg\",\"bdh\",\"bdi\",\"beg\",\"beh\",\"bei\",\"bfg\",\"bfh\",\"bfi\",\"cdg\",\"cdh\",\"cdi\",\"ceg\",\"ceh\",\"cei\",\"cfg\",\"cfh\",\"cfi\"]"),
                new QuestionService.TestCaseInput("7", "[\"p\",\"q\",\"r\",\"s\"]"),
                new QuestionService.TestCaseInput("9", "[\"w\",\"x\",\"y\",\"z\"]"),
                new QuestionService.TestCaseInput("22", "[\"aa\",\"ab\",\"ac\",\"ba\",\"bb\",\"bc\",\"ca\",\"cb\",\"cc\"]"),
                new QuestionService.TestCaseInput("79", "[\"pw\",\"px\",\"py\",\"pz\",\"qw\",\"qx\",\"qy\",\"qz\",\"rw\",\"rx\",\"ry\",\"rz\",\"sw\",\"sx\",\"sy\",\"sz\"]"),
                new QuestionService.TestCaseInput("8", "[\"t\",\"u\",\"v\"]")
            )
        );

        // 16. Remove Nth Node From End of List
        questionService.createQuestionWithTestCases(
            "Remove Nth Node From End of List",
            "Given the head of a linked list, remove the nth node from the end of the list and return its head.",
            Questions.Difficulty.MEDIUM,
            List.of(
                new QuestionService.TestCaseInput("[1,2,3,4,5]\n2", "[1,2,3,5]"),
                new QuestionService.TestCaseInput("[1]\n1", "[]"),
                new QuestionService.TestCaseInput("[1,2]\n1", "[1]"),
                new QuestionService.TestCaseInput("[1,2]\n2", "[2]"),
                new QuestionService.TestCaseInput("[1,2,3,4,5]\n5", "[2,3,4,5]"),
                new QuestionService.TestCaseInput("[1,2,3,4,5]\n1", "[1,2,3,4]"),
                new QuestionService.TestCaseInput("[1,2,3]\n2", "[1,3]"),
                new QuestionService.TestCaseInput("[1,2,3,4]\n2", "[1,2,4]"),
                new QuestionService.TestCaseInput("[1,2,3,4,5,6]\n3", "[1,2,3,5,6]"),
                new QuestionService.TestCaseInput("[1,2]\n1", "[1]"),
                new QuestionService.TestCaseInput("[1,2,3,4,5,6,7,8,9,10]\n5", "[1,2,3,4,5,7,8,9,10]"),
                new QuestionService.TestCaseInput("[1,2,3,4,5]\n3", "[1,2,4,5]"),
                new QuestionService.TestCaseInput("[9,8,7,6,5]\n2", "[9,8,7,5]")
            )
        );

        // 17. Generate Parentheses
        questionService.createQuestionWithTestCases(
            "Generate Parentheses",
            "Given n pairs of parentheses, write a function to generate all combinations of well-formed parentheses.",
            Questions.Difficulty.MEDIUM,
            List.of(
                new QuestionService.TestCaseInput("3", "[\"((()))\",\"(()())\",\"(())()\",\"()(())\",\"()()()\"]"),
                new QuestionService.TestCaseInput("1", "[\"()\"]"),
                new QuestionService.TestCaseInput("2", "[\"(())\",\"()()\"]"),
                new QuestionService.TestCaseInput("4", "[\"(((())))\",\"((()()))\",\"((())())\",\"((()))()\",\"(()(()))\",\"(()()())\",\"(()())()\",\"(())(())\",\"(())()()\",\"()((()))\",\"()(()())\",\"()(())()\",\"()()(())\",\"()()()()\"]"),
                new QuestionService.TestCaseInput("0", "[]")
            )
        );

        // 18. Merge k Sorted Lists
        questionService.createQuestionWithTestCases(
            "Merge k Sorted Lists",
            "You are given an array of k linked-lists lists, each linked-list is sorted in ascending order. Merge all the linked-lists into one sorted linked-list and return it.",
            Questions.Difficulty.MEDIUM,
            List.of(
                new QuestionService.TestCaseInput("[[1,4,5],[1,3,4],[2,6]]", "[1,1,2,3,4,4,5,6]"),
                new QuestionService.TestCaseInput("[]", "[]"),
                new QuestionService.TestCaseInput("[[]]", "[]"),
                new QuestionService.TestCaseInput("[[1,2,3]]", "[1,2,3]"),
                new QuestionService.TestCaseInput("[[1],[2],[3]]", "[1,2,3]"),
                new QuestionService.TestCaseInput("[[1,4,5],[1,3,4],[2,6],[7,8,9]]", "[1,1,2,3,4,4,5,6,7,8,9]"),
                new QuestionService.TestCaseInput("[[],[1,2],[],[3,4]]", "[1,2,3,4]"),
                new QuestionService.TestCaseInput("[[1,1,1],[2,2,2],[3,3,3]]", "[1,1,1,2,2,2,3,3,3]"),
                new QuestionService.TestCaseInput("[[1,2,3,4,5]]", "[1,2,3,4,5]")
            )
        );

        // 19. Search in Rotated Sorted Array
        questionService.createQuestionWithTestCases(
            "Search in Rotated Sorted Array",
            "There is an integer array nums sorted in ascending order (with distinct values). Given the array nums after the possible rotation and an integer target, return the index of target if it is in nums, or -1 if it is not in nums.",
            Questions.Difficulty.MEDIUM,
            List.of(
                new QuestionService.TestCaseInput("[4,5,6,7,0,1,2]\n0", "4"),
                new QuestionService.TestCaseInput("[4,5,6,7,0,1,2]\n3", "-1"),
                new QuestionService.TestCaseInput("[1]\n0", "-1"),
                new QuestionService.TestCaseInput("[1,3]\n3", "1"),
                new QuestionService.TestCaseInput("[3,1]\n1", "1"),
                new QuestionService.TestCaseInput("[5,1,3]\n3", "2"),
                new QuestionService.TestCaseInput("[4,5,6,7,8,1,2,3]\n8", "4"),
                new QuestionService.TestCaseInput("[4,5,6,7,0,1,2]\n4", "0"),
                new QuestionService.TestCaseInput("[4,5,6,7,0,1,2]\n2", "6"),
                new QuestionService.TestCaseInput("[6,7,0,1,2,4,5]\n0", "2"),
                new QuestionService.TestCaseInput("[1]\n1", "0"),
                new QuestionService.TestCaseInput("[3,5,1]\n3", "0"),
                new QuestionService.TestCaseInput("[5,1,2,3,4]\n1", "1"),
                new QuestionService.TestCaseInput("[3,4,5,6,1,2]\n2", "5")
            )
        );

        // 20. Combination Sum
        questionService.createQuestionWithTestCases(
            "Combination Sum",
            "Given an array of distinct integers candidates and a target integer target, return a list of all unique combinations of candidates where the chosen numbers sum to target.",
            Questions.Difficulty.MEDIUM,
            List.of(
                new QuestionService.TestCaseInput("[2,3,6,7]\n7", "[[2,2,3],[7]]"),
                new QuestionService.TestCaseInput("[2,3,5]\n8", "[[2,2,2,2],[2,3,3],[3,5]]"),
                new QuestionService.TestCaseInput("[2]\n1", "[]"),
                new QuestionService.TestCaseInput("[1]\n1", "[[1]]"),
                new QuestionService.TestCaseInput("[1,2]\n3", "[[1,1,1],[1,2]]"),
                new QuestionService.TestCaseInput("[2,3,7]\n18", "[[2,2,2,2,2,2,2,2,2],[2,2,2,2,2,2,3,3],[2,2,2,2,3,7],[2,2,2,3,3,3,3],[2,2,3,3,3,3,?],[2,2,3,3,7],[2,7,7],[3,3,3,3,3,3]]"),
                new QuestionService.TestCaseInput("[2,5]\n10", "[[2,2,2,2,2],[5,5]]"),
                new QuestionService.TestCaseInput("[3,4,5]\n8", "[[3,5],[4,4]]"),
                new QuestionService.TestCaseInput("[2,4,6]\n7", "[]")
            )
        );

        // 21. Permutations
        questionService.createQuestionWithTestCases(
            "Permutations",
            "Given an array nums of distinct integers, return all the possible permutations.",
            Questions.Difficulty.MEDIUM,
            List.of(
                new QuestionService.TestCaseInput("[1,2,3]", "[[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]"),
                new QuestionService.TestCaseInput("[0,1]", "[[0,1],[1,0]]"),
                new QuestionService.TestCaseInput("[1]", "[[1]]"),
                new QuestionService.TestCaseInput("[]", "[[]]"),
                new QuestionService.TestCaseInput("[1,2]", "[[1,2],[2,1]]"),
                new QuestionService.TestCaseInput("[1,2,3,4]", "[[1,2,3,4],[1,2,4,3],[1,3,2,4],[1,3,4,2],[1,4,2,3],[1,4,3,2],[2,1,3,4],[2,1,4,3],[2,3,1,4],[2,3,4,1],[2,4,1,3],[2,4,3,1],[3,1,2,4],[3,1,4,2],[3,2,1,4],[3,2,4,1],[3,4,1,2],[3,4,2,1],[4,1,2,3],[4,1,3,2],[4,2,1,3],[4,2,3,1],[4,3,1,2],[4,3,2,1]]")
            )
        );

        // 22. Course Schedule
        questionService.createQuestionWithTestCases(
            "Course Schedule",
            "There are a total of numCourses courses you have to take, labeled from 0 to numCourses - 1. Return true if you can finish all courses.",
            Questions.Difficulty.MEDIUM,
            List.of(
                new QuestionService.TestCaseInput("2\n[[1,0]]", "true"),
                new QuestionService.TestCaseInput("2\n[[1,0],[0,1]]", "false"),
                new QuestionService.TestCaseInput("1\n[]", "true"),
                new QuestionService.TestCaseInput("3\n[[1,0],[2,1]]", "true"),
                new QuestionService.TestCaseInput("3\n[[1,0],[2,0]]", "true"),
                new QuestionService.TestCaseInput("3\n[[1,0],[0,2],[2,1]]", "false"),
                new QuestionService.TestCaseInput("4\n[[1,0],[2,1],[3,2]]", "true"),
                new QuestionService.TestCaseInput("5\n[[1,0],[0,1],[2,3],[3,4]]", "false"),
                new QuestionService.TestCaseInput("2\n[]", "true"),
                new QuestionService.TestCaseInput("4\n[[1,0],[2,0],[3,1],[3,2]]", "true"),
                new QuestionService.TestCaseInput("3\n[[1,0],[1,2],[0,1]]", "false"),
                new QuestionService.TestCaseInput("2\n[[0,1]]", "true"),
                new QuestionService.TestCaseInput("6\n[[1,0],[2,1],[3,2],[4,2],[5,3],[5,4]]", "true"),
                new QuestionService.TestCaseInput("3\n[[0,1],[0,2],[1,2]]", "true"),
                new QuestionService.TestCaseInput("2\n[[1,0],[0,1]]", "false")
            )
        );

        // 23. Number of Islands
        questionService.createQuestionWithTestCases(
            "Number of Islands",
            "Given an m x n 2D binary grid which represents a map of '1's (land) and '0's (water), return the number of islands.",
            Questions.Difficulty.MEDIUM,
            List.of(
                new QuestionService.TestCaseInput("[[\"1\",\"1\",\"1\",\"1\",\"0\"],[\"1\",\"1\",\"0\",\"1\",\"0\"],[\"1\",\"1\",\"0\",\"0\",\"0\"],[\"0\",\"0\",\"0\",\"0\",\"0\"]]", "1"),
                new QuestionService.TestCaseInput("[[\"1\",\"1\",\"0\",\"0\",\"0\"],[\"1\",\"1\",\"0\",\"0\",\"0\"],[\"0\",\"0\",\"1\",\"0\",\"0\"],[\"0\",\"0\",\"0\",\"1\",\"1\"]]", "3"),
                new QuestionService.TestCaseInput("[[]]", "0"),
                new QuestionService.TestCaseInput("[[\"1\"]]", "1"),
                new QuestionService.TestCaseInput("[[\"0\"]]", "0"),
                new QuestionService.TestCaseInput("[[\"1\",\"1\"],[\"1\",\"1\"]]", "1"),
                new QuestionService.TestCaseInput("[[\"1\",\"0\"],[\"0\",\"1\"]]", "2"),
                new QuestionService.TestCaseInput("[[\"1\",\"0\",\"1\",\"0\",\"1\"],[\"0\",\"1\",\"0\",\"1\",\"0\"],[\"1\",\"0\",\"1\",\"0\",\"1\"],[\"0\",\"1\",\"0\",\"1\",\"0\"]]", "9"),
                new QuestionService.TestCaseInput("[[\"1\",\"1\",\"1\"],[\"0\",\"1\",\"0\"],[\"1\",\"1\",\"1\"]]", "1"),
                new QuestionService.TestCaseInput("[[\"1\",\"1\",\"1\",\"1\",\"1\",\"1\"],[\"1\",\"0\",\"0\",\"0\",\"0\",\"1\"],[\"1\",\"0\",\"1\",\"1\",\"0\",\"1\"],[\"1\",\"0\",\"1\",\"1\",\"0\",\"1\"],[\"1\",\"0\",\"0\",\"0\",\"0\",\"1\"],[\"1\",\"1\",\"1\",\"1\",\"1\",\"1\"]]", "2"),
                new QuestionService.TestCaseInput("[[\"0\",\"0\",\"0\"],[\"0\",\"0\",\"0\"],[\"0\",\"0\",\"0\"]]", "0"),
                new QuestionService.TestCaseInput("[[\"1\",\"0\",\"0\"],[\"0\",\"1\",\"0\"],[\"0\",\"0\",\"1\"]]", "3"),
                new QuestionService.TestCaseInput("[[\"1\",\"1\",\"0\",\"1\"],[\"1\",\"1\",\"0\",\"0\"],[\"0\",\"0\",\"1\",\"1\"],[\"0\",\"0\",\"1\",\"1\"]]", "3"),
                new QuestionService.TestCaseInput("[[\"1\"]]", "1"),
                new QuestionService.TestCaseInput("[[\"1\",\"0\",\"1\"]]", "2")
            )
        );

        // 24. LRU Cache
        questionService.createQuestionWithTestCases(
            "LRU Cache",
            "Design a data structure that follows the constraints of a Least Recently Used (LRU) cache.",
            Questions.Difficulty.MEDIUM,
            List.of(
                new QuestionService.TestCaseInput("2\nget 1\nput 1 1\nput 2 2\nget 1\nput 3 3\nget 2\nput 4 4\nget 1\nget 3\nget 4", "-1,1,-1,-1,3,4"),
                new QuestionService.TestCaseInput("1\nput 2 1\nget 2\nput 3 2\nget 2\nget 3", "1,-1,2"),
                new QuestionService.TestCaseInput("2\nget 2\nput 2 6\nget 1\nput 1 5\nput 1 2\nget 1\nget 2", "-1,-1,2,6"),
                new QuestionService.TestCaseInput("3\nput 1 1\nput 2 2\nput 3 3\nput 4 4\nget 4\nget 3\nget 2\nget 1", "4,3,2,-1")
            )
        );

        // 25. Longest Increasing Subsequence
        questionService.createQuestionWithTestCases(
            "Longest Increasing Subsequence",
            "Given an integer array nums, return the length of the longest strictly increasing subsequence.",
            Questions.Difficulty.MEDIUM,
            List.of(
                new QuestionService.TestCaseInput("[10,9,2,5,3,7,101,18]", "4"),
                new QuestionService.TestCaseInput("[0,1,0,3,2,3]", "4"),
                new QuestionService.TestCaseInput("[7,7,7,7,7,7,7]", "1"),
                new QuestionService.TestCaseInput("[1,3,6,7,9,4,10,5,6]", "6"),
                new QuestionService.TestCaseInput("[]", "0"),
                new QuestionService.TestCaseInput("[1]", "1"),
                new QuestionService.TestCaseInput("[2,1]", "1"),
                new QuestionService.TestCaseInput("[1,2,3,4,5]", "5"),
                new QuestionService.TestCaseInput("[5,4,3,2,1]", "1"),
                new QuestionService.TestCaseInput("[1,2,5,3,4]", "4"),
                new QuestionService.TestCaseInput("[10,9,2,5,3,7,101,18]", "4"),
                new QuestionService.TestCaseInput("[4,10,4,3,8,9]", "3"),
                new QuestionService.TestCaseInput("[-1,-2,-3,-4]", "1"),
                new QuestionService.TestCaseInput("[1,100,2,3,4,5]", "5"),
                new QuestionService.TestCaseInput("[1,2,3,1,2,3,4]", "4")
            )
        );

        // 26. Unique Paths
        questionService.createQuestionWithTestCases(
            "Unique Paths",
            "A robot is located at the top-left corner of a m x n grid. The robot can only move either down or right at any point in time. How many possible unique paths are there?",
            Questions.Difficulty.MEDIUM,
            List.of(
                new QuestionService.TestCaseInput("3\n7", "28"),
                new QuestionService.TestCaseInput("3\n2", "3"),
                new QuestionService.TestCaseInput("7\n3", "28"),
                new QuestionService.TestCaseInput("3\n3", "6"),
                new QuestionService.TestCaseInput("1\n1", "1"),
                new QuestionService.TestCaseInput("1\n10", "1"),
                new QuestionService.TestCaseInput("10\n1", "1"),
                new QuestionService.TestCaseInput("2\n2", "2"),
                new QuestionService.TestCaseInput("4\n4", "20"),
                new QuestionService.TestCaseInput("5\n5", "70"),
                new QuestionService.TestCaseInput("10\n10", "48620"),
                new QuestionService.TestCaseInput("2\n3", "3"),
                new QuestionService.TestCaseInput("3\n4", "10"),
                new QuestionService.TestCaseInput("15\n15", "40116600")
            )
        );

        // 27. House Robber
        questionService.createQuestionWithTestCases(
            "House Robber",
            "You are a professional robber planning to rob houses along a street. Return the maximum amount of money you can rob tonight without alerting the police.",
            Questions.Difficulty.MEDIUM,
            List.of(
                new QuestionService.TestCaseInput("[1,2,3,1]", "4"),
                new QuestionService.TestCaseInput("[2,7,9,3,1]", "12"),
                new QuestionService.TestCaseInput("[2,1,1,2]", "4"),
                new QuestionService.TestCaseInput("[1]", "1"),
                new QuestionService.TestCaseInput("[2,1]", "2"),
                new QuestionService.TestCaseInput("[1,2]", "2"),
                new QuestionService.TestCaseInput("[5,5,10,100,10,5]", "110"),
                new QuestionService.TestCaseInput("[2,7,9,3,1]", "12"),
                new QuestionService.TestCaseInput("[1,3,1,3,100]", "103"),
                new QuestionService.TestCaseInput("[10,1,1,10]", "20"),
                new QuestionService.TestCaseInput("[]", "0"),
                new QuestionService.TestCaseInput("[0,0,0,0]", "0"),
                new QuestionService.TestCaseInput("[1,2,3,4,5,6,7,8,9,10]", "30")
            )
        );

        // 28. Maximum Product Subarray
        questionService.createQuestionWithTestCases(
            "Maximum Product Subarray",
            "Given an integer array nums, find a subarray that has the largest product, and return the product.",
            Questions.Difficulty.MEDIUM,
            List.of(
                new QuestionService.TestCaseInput("[2,3,-2,4]", "6"),
                new QuestionService.TestCaseInput("[-2,0,-1]", "0"),
                new QuestionService.TestCaseInput("[-2]", "-2"),
                new QuestionService.TestCaseInput("[0,2]", "2"),
                new QuestionService.TestCaseInput("[3,-1,4]", "4"),
                new QuestionService.TestCaseInput("[-2,3,-4]", "24"),
                new QuestionService.TestCaseInput("[0,0,0]", "0"),
                new QuestionService.TestCaseInput("[-2,-3,-4]", "12"),
                new QuestionService.TestCaseInput("[1,-2,-3,0,7,-8,-2]", "112"),
                new QuestionService.TestCaseInput("[2,3,-2,4,-1]", "48"),
                new QuestionService.TestCaseInput("[-2,0,-1,-2]", "2"),
                new QuestionService.TestCaseInput("[2,-5,-2,-4,3]", "24"),
                new QuestionService.TestCaseInput("[-3,0,1,-2]", "2"),
                new QuestionService.TestCaseInput("[3,-1,2,6]", "36"),
                new QuestionService.TestCaseInput("[2,3,-2,4]", "6")
            )
        );

        // 29. Palindrome Partitioning
        questionService.createQuestionWithTestCases(
            "Palindrome Partitioning",
            "Given a string s, partition s such that every substring of the partition is a palindrome. Return all possible palindrome partitioning of s.",
            Questions.Difficulty.MEDIUM,
            List.of(
                new QuestionService.TestCaseInput("aab", "[[\"a\",\"a\",\"b\"],[\"aa\",\"b\"]]"),
                new QuestionService.TestCaseInput("a", "[[\"a\"]]"),
                new QuestionService.TestCaseInput("aa", "[[\"a\",\"a\"],[\"aa\"]]"),
                new QuestionService.TestCaseInput("aaa", "[[\"a\",\"a\",\"a\"],[\"a\",\"aa\"],[\"aa\",\"a\"],[\"aaa\"]]"),
                new QuestionService.TestCaseInput("ab", "[[\"a\",\"b\"]]"),
                new QuestionService.TestCaseInput("racecar", "[[\"r\",\"a\",\"c\",\"e\",\"c\",\"a\",\"r\"],[\"r\",\"a\",\"c\",\"ec\",\"a\",\"r\"],[\"r\",\"a\",\"cec\",\"a\",\"r\"],[\"r\",\"aceca\",\"r\"],[\"racecar\"]]"),
                new QuestionService.TestCaseInput("bb", "[[\"b\",\"b\"],[\"bb\"]]"),
                new QuestionService.TestCaseInput("aba", "[[\"a\",\"b\",\"a\"],[\"aba\"]]"),
                new QuestionService.TestCaseInput("abc", "[[\"a\",\"b\",\"c\"]]"),
                new QuestionService.TestCaseInput("aaaa", "[[\"a\",\"a\",\"a\",\"a\"],[\"a\",\"a\",\"aa\"],[\"a\",\"aa\",\"a\"],[\"aa\",\"a\",\"a\"],[\"aa\",\"aa\"],[\"a\",\"aaa\"],[\"aaa\",\"a\"],[\"aaaa\"]]")
            )
        );

        System.out.println("Seeded 20 MEDIUM questions");
    }

    private void seedHardQuestions() {
        // 30. Median of Two Sorted Arrays
        questionService.createQuestionWithTestCases(
            "Median of Two Sorted Arrays",
            "Given two sorted arrays nums1 and nums2 of size m and n respectively, return the median of the two sorted arrays. The overall run time complexity should be O(log (m+n)).",
            Questions.Difficulty.HARD,
            List.of(
                new QuestionService.TestCaseInput("[1,3]\n[2]", "2.0"),
                new QuestionService.TestCaseInput("[1,2]\n[3,4]", "2.5"),
                new QuestionService.TestCaseInput("[]\n[1]", "1.0"),
                new QuestionService.TestCaseInput("[2]\n[]", "2.0"),
                new QuestionService.TestCaseInput("[1,2,3]\n[4,5,6,7,8]", "4.0"),
                new QuestionService.TestCaseInput("[1,2,3,4,5]\n[6,7,8,9,10]", "5.5"),
                new QuestionService.TestCaseInput("[1,3,5,7]\n[2,4,6,8]", "4.5"),
                new QuestionService.TestCaseInput("[1,2,3,4]\n[5,6]", "3.5"),
                new QuestionService.TestCaseInput("[0,0]\n[0,0]", "0.0"),
                new QuestionService.TestCaseInput("[]\n[2,3]", "2.5"),
                new QuestionService.TestCaseInput("[1,1,1]\n[2,2,2]", "1.5"),
                new QuestionService.TestCaseInput("[1]\n[1]", "1.0"),
                new QuestionService.TestCaseInput("[100000]\n[100001]", "100000.5"),
                new QuestionService.TestCaseInput("[1,1,3,3]\n[1,1,3,3]", "2.0"),
                new QuestionService.TestCaseInput("[1,2,3,4,5,6]\n[7,8,9,10,11,12]", "6.5"),
                new QuestionService.TestCaseInput("[-5,-3,-1]\n[2,4,6,8]", "1.5"),
                new QuestionService.TestCaseInput("[1,2]\n[3]", "2.0"),
                new QuestionService.TestCaseInput("[1]\n[2,3,4]", "2.5")
            )
        );

        // 31. Regular Expression Matching
        questionService.createQuestionWithTestCases(
            "Regular Expression Matching",
            "Given an input string s and a pattern p, implement regular expression matching with support for '.' and '*'.",
            Questions.Difficulty.HARD,
            List.of(
                new QuestionService.TestCaseInput("aa\na", "false"),
                new QuestionService.TestCaseInput("aa\na*", "true"),
                new QuestionService.TestCaseInput("ab\n.*", "true"),
                new QuestionService.TestCaseInput("aab\nc*a*b", "true"),
                new QuestionService.TestCaseInput("mississippi\nmis*is*p*.", "false"),
                new QuestionService.TestCaseInput("a\na", "true"),
                new QuestionService.TestCaseInput("a\n.", "true"),
                new QuestionService.TestCaseInput("a\n.*", "true"),
                new QuestionService.TestCaseInput("ab\n.*c", "false"),
                new QuestionService.TestCaseInput("aaa\na*a", "true"),
                new QuestionService.TestCaseInput("aaa\naaa", "true"),
                new QuestionService.TestCaseInput("aaa\naaaa", "false"),
                new QuestionService.TestCaseInput("a\nab*", "true"),
                new QuestionService.TestCaseInput("bbbba\n.*a*a", "true"),
                new QuestionService.TestCaseInput("\na*", "true"),
                new QuestionService.TestCaseInput("a\nab*a", "false"),
                new QuestionService.TestCaseInput("aaaaaaaaaaaaab\na*a*a*a*a*a*a*a*a*a*c", "false"),
                new QuestionService.TestCaseInput("aasdfasdfasdfasdfas\naasdf.*asdf.*asdf.*asdf.*s", "true"),
                new QuestionService.TestCaseInput("abc\n.*", "true"),
                new QuestionService.TestCaseInput("a\nb*", "false")
            )
        );

        // 32. Trapping Rain Water
        questionService.createQuestionWithTestCases(
            "Trapping Rain Water",
            "Given n non-negative integers representing an elevation map where the width of each bar is 1, compute how much water it can trap after raining.",
            Questions.Difficulty.HARD,
            List.of(
                new QuestionService.TestCaseInput("[0,1,0,2,1,0,1,3,2,1,2,1]", "6"),
                new QuestionService.TestCaseInput("[4,2,0,3,2,5]", "9"),
                new QuestionService.TestCaseInput("[]", "0"),
                new QuestionService.TestCaseInput("[1]", "0"),
                new QuestionService.TestCaseInput("[2,1,2]", "1"),
                new QuestionService.TestCaseInput("[3,0,2,0,4]", "7"),
                new QuestionService.TestCaseInput("[5,4,3,2,1]", "0"),
                new QuestionService.TestCaseInput("[1,2,3,4,5]", "0"),
                new QuestionService.TestCaseInput("[3,2,1,2,3]", "4"),
                new QuestionService.TestCaseInput("[0,1,0,2,1,0,1,3,2,1,2,1]", "6"),
                new QuestionService.TestCaseInput("[6,4,2,0,3,2,0,3,1,4,5,3,2,7,5,3,0,1,2,1,3,4,6,8,1,3]", "83"),
                new QuestionService.TestCaseInput("[5,5,1,7,1,1,5,2,7,6]", "23"),
                new QuestionService.TestCaseInput("[1,0,1,0,1,0,1]", "3"),
                new QuestionService.TestCaseInput("[4,0,4,0,4,0,4]", "12"),
                new QuestionService.TestCaseInput("[2,0,2]", "2"),
                new QuestionService.TestCaseInput("[0,0,0,0]", "0"),
                new QuestionService.TestCaseInput("[10,0,10,0,10]", "30"),
                new QuestionService.TestCaseInput("[1,2,1,2,1,2]", "2"),
                new QuestionService.TestCaseInput("[5,1,5,1,5,1,5]", "12"),
                new QuestionService.TestCaseInput("[0]", "0")
            )
        );

        // 33. Word Break
        questionService.createQuestionWithTestCases(
            "Word Break",
            "Given a string s and a dictionary of strings wordDict, return true if s can be segmented into a space-separated sequence of one or more dictionary words.",
            Questions.Difficulty.HARD,
            List.of(
                new QuestionService.TestCaseInput("leetcode\nleet,code", "true"),
                new QuestionService.TestCaseInput("applepenapple\napple,pen", "true"),
                new QuestionService.TestCaseInput("catsandog\ncats,dog,sand,and,cat", "false"),
                new QuestionService.TestCaseInput("a\nb", "false"),
                new QuestionService.TestCaseInput("aaaaaaa\naa,aaa", "true"),
                new QuestionService.TestCaseInput("cars\ncar,ca,rs", "true"),
                new QuestionService.TestCaseInput("bb\na,b,bbb,bbbb", "true"),
                new QuestionService.TestCaseInput("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaab\na,aa,aaa,aaaa,aaaaa,aaaaaa,aaaaaaa,aaaaaaaa,aaaaaaaaa,aaaaaaaaaa", "false"),
                new QuestionService.TestCaseInput("goalspecial\ngo,goal,goals,special", "true"),
                new QuestionService.TestCaseInput("abcd\na,abc,b,cd", "true"),
                new QuestionService.TestCaseInput("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaab\na,aa,aaa,aaaa,aaaaa,aaaaaa,aaaaaaa,aaaaaaaa,aaaaaaaaa,aaaaaaaaaa", "false"),
                new QuestionService.TestCaseInput("a\na", "true"),
                new QuestionService.TestCaseInput("ab\nb,a", "true"),
                new QuestionService.TestCaseInput("aaaaaaa\na,aa,aaa,aaaa", "true"),
                new QuestionService.TestCaseInput("dog\ncat,dog", "true"),
                new QuestionService.TestCaseInput("catanddog\ncat,and,dog", "true"),
                new QuestionService.TestCaseInput("ab\nb", "false"),
                new QuestionService.TestCaseInput("abcd\na,abc,b,cd,abcd", "true"),
                new QuestionService.TestCaseInput("aaaaaaaaa\na,aa,aaa,aaaa", "true"),
                new QuestionService.TestCaseInput("a\na,b,c", "true")
            )
        );

        // 34. Longest Valid Parentheses
        questionService.createQuestionWithTestCases(
            "Longest Valid Parentheses",
            "Given a string containing just the characters '(' and ')', find the length of the longest valid (well-formed) parentheses substring.",
            Questions.Difficulty.HARD,
            List.of(
                new QuestionService.TestCaseInput("(()", "2"),
                new QuestionService.TestCaseInput(")()())", "4"),
                new QuestionService.TestCaseInput("", "0"),
                new QuestionService.TestCaseInput("()()", "4"),
                new QuestionService.TestCaseInput("((()))", "6"),
                new QuestionService.TestCaseInput("()(()", "2"),
                new QuestionService.TestCaseInput("(()()", "4"),
                new QuestionService.TestCaseInput("())", "2"),
                new QuestionService.TestCaseInput("((((", "0"),
                new QuestionService.TestCaseInput("))))", "0"),
                new QuestionService.TestCaseInput("(()))())(", "4"),
                new QuestionService.TestCaseInput("()(()())", "8"),
                new QuestionService.TestCaseInput(")()())()()", "4"),
                new QuestionService.TestCaseInput("()((())", "4"),
                new QuestionService.TestCaseInput("(()())", "6"),
                new QuestionService.TestCaseInput("((())", "4"),
                new QuestionService.TestCaseInput("())()()", "4"),
                new QuestionService.TestCaseInput("((()", "2"),
                new QuestionService.TestCaseInput(")", "0"),
                new QuestionService.TestCaseInput("(", "0"),
                new QuestionService.TestCaseInput(")(", "0")
            )
        );

        // 35. Minimum Window Substring
        questionService.createQuestionWithTestCases(
            "Minimum Window Substring",
            "Given two strings s and t of lengths m and n respectively, return the minimum window substring of s such that every character in t is included in the window.",
            Questions.Difficulty.HARD,
            List.of(
                new QuestionService.TestCaseInput("ADOBECODEBANC\nABC", "BANC"),
                new QuestionService.TestCaseInput("a\na", "a"),
                new QuestionService.TestCaseInput("a\naa", ""),
                new QuestionService.TestCaseInput("ab\nc", ""),
                new QuestionService.TestCaseInput("ab\nb", "b"),
                new QuestionService.TestCaseInput("aa\nab", ""),
                new QuestionService.TestCaseInput("bdab\nab", "ab"),
                new QuestionService.TestCaseInput("cabwefgewcwaefgcf\ncae", "cwae"),
                new QuestionService.TestCaseInput("bba\nab", "ba"),
                new QuestionService.TestCaseInput("baa\nab", "ba"),
                new QuestionService.TestCaseInput("aaab\nab", "ab"),
                new QuestionService.TestCaseInput("abcd\nabc", "abc"),
                new QuestionService.TestCaseInput("a\nb", ""),
                new QuestionService.TestCaseInput("ab\nb", "b"),
                new QuestionService.TestCaseInput("ADOBECODEBANC\nABC", "BANC"),
                new QuestionService.TestCaseInput("abcdef\ngh", ""),
                new QuestionService.TestCaseInput("this is a test string\ntist", "t stri"),
                new QuestionService.TestCaseInput("aabdec\nabc", "abdec"),
                new QuestionService.TestCaseInput("abdabca\nabc", "abc"),
                new QuestionService.TestCaseInput("adcad\nabc", "")
            )
        );

        // 36. Merge Intervals
        questionService.createQuestionWithTestCases(
            "Merge Intervals",
            "Given an array of intervals where intervals[i] = [starti, endi], merge all overlapping intervals, and return an array of the non-overlapping intervals that cover all the intervals in the input.",
            Questions.Difficulty.HARD,
            List.of(
                new QuestionService.TestCaseInput("[[1,3],[2,6],[8,10],[15,18]]", "[[1,6],[8,10],[15,18]]"),
                new QuestionService.TestCaseInput("[[1,4],[4,5]]", "[[1,5]]"),
                new QuestionService.TestCaseInput("[]", "[]"),
                new QuestionService.TestCaseInput("[[1,4]]", "[[1,4]]"),
                new QuestionService.TestCaseInput("[[1,4],[0,4]]", "[[0,4]]"),
                new QuestionService.TestCaseInput("[[1,4],[2,3]]", "[[1,4]]"),
                new QuestionService.TestCaseInput("[[1,3],[2,6],[8,10],[15,18]]", "[[1,6],[8,10],[15,18]]"),
                new QuestionService.TestCaseInput("[[1,4],[0,2],[3,5]]", "[[0,5]]"),
                new QuestionService.TestCaseInput("[[2,3],[4,5],[6,7],[8,9],[1,10]]", "[[1,10]]"),
                new QuestionService.TestCaseInput("[[1,5],[1,3]]", "[[1,5]]"),
                new QuestionService.TestCaseInput("[[2,6],[1,3],[8,10],[15,18]]", "[[1,6],[8,10],[15,18]]"),
                new QuestionService.TestCaseInput("[[1,4],[2,6],[3,5]]", "[[1,6]]"),
                new QuestionService.TestCaseInput("[[1,2],[3,4],[5,6]]", "[[1,2],[3,4],[5,6]]"),
                new QuestionService.TestCaseInput("[[1,10],[2,6],[3,5],[7,9]]", "[[1,10]]"),
                new QuestionService.TestCaseInput("[[-1,0],[-2,-1]]", "[[-2,0]]"),
                new QuestionService.TestCaseInput("[[1,10],[10,20]]", "[[1,20]]")
            )
        );

        // 37. Sliding Window Maximum
        questionService.createQuestionWithTestCases(
            "Sliding Window Maximum",
            "You are given an array of integers nums, there is a sliding window of size k which is moving from the very left of the array to the very right. Return the max sliding window.",
            Questions.Difficulty.HARD,
            List.of(
                new QuestionService.TestCaseInput("[1,-1]\n1", "[1,-1]"),
                new QuestionService.TestCaseInput("[9,11]\n2", "[11]"),
                new QuestionService.TestCaseInput("[4,-2]\n2", "[4]"),
                new QuestionService.TestCaseInput("[1,3,1,2,0,5]\n3", "[3,3,2,5]"),
                new QuestionService.TestCaseInput("[9,10,9,-7,-4,-8,2,-6]\n5", "[10,10,9,2]"),
                new QuestionService.TestCaseInput("[5,4,3,2,1]\n3", "[5,4,3]"),
                new QuestionService.TestCaseInput("[1,2,3,4,5]\n3", "[3,4,5]"),
                new QuestionService.TestCaseInput("[1,3,-1,-3,5,3,6,7]\n2", "[3,3,-1,5,5,6,7]"),
                new QuestionService.TestCaseInput("[1,3,-1,-3,5,3,6,7]\n4", "[3,5,5,6,7]"),
                new QuestionService.TestCaseInput("[7,6,5,4,3,2,1]\n3", "[7,6,5,4,3]"),
                new QuestionService.TestCaseInput("[1,1,1,1,1]\n3", "[1,1,1]"),
                new QuestionService.TestCaseInput("[-1,-2,-3,-4,-5]\n3", "[-1,-2,-3]"),
                new QuestionService.TestCaseInput("[1,3,-1,-3,5,3,6,7]\n8", "[7]"),
                new QuestionService.TestCaseInput("[1,-1,1,-1,1]\n2", "[1,1,1,1]"),
                new QuestionService.TestCaseInput("[8,7,6,5,4,3,2,1]\n4", "[8,7,6,5,4]"),
                new QuestionService.TestCaseInput("[1,3,-1,-3,5,3,6,7]\n3", "[3,3,5,5,6,7]"),
                new QuestionService.TestCaseInput("[1]\n1", "[1]")
            )
        );

        // 38. Edit Distance
        questionService.createQuestionWithTestCases(
            "Edit Distance",
            "Given two strings word1 and word2, return the minimum number of operations required to convert word1 to word2. You have the following three operations permitted on a word: Insert a character, Delete a character, Replace a character.",
            Questions.Difficulty.HARD,
            List.of(
                new QuestionService.TestCaseInput("horse\nros", "3"),
                new QuestionService.TestCaseInput("intention\nexecution", "5"),
                new QuestionService.TestCaseInput("\n", "0"),
                new QuestionService.TestCaseInput("a\n", "1"),
                new QuestionService.TestCaseInput("\na", "1"),
                new QuestionService.TestCaseInput("a\na", "0"),
                new QuestionService.TestCaseInput("ab\nba", "2"),
                new QuestionService.TestCaseInput("abc\nabc", "0"),
                new QuestionService.TestCaseInput("abc\ndef", "3"),
                new QuestionService.TestCaseInput("kitten\nsitting", "3"),
                new QuestionService.TestCaseInput("flaw\nlawn", "2"),
                new QuestionService.TestCaseInput("intention\nexecution", "5"),
                new QuestionService.TestCaseInput("'\nab", "2"),
                new QuestionService.TestCaseInput("ab\n'", "2"),
                new QuestionService.TestCaseInput("sunday\nsaturday", "3"),
                new QuestionService.TestCaseInput("algorithm\naltruistic", "6"),
                new QuestionService.TestCaseInput("a\nb", "1"),
                new QuestionService.TestCaseInput("abcd\nabcd", "0"),
                new QuestionService.TestCaseInput("abcde\n", "5"),
                new QuestionService.TestCaseInput("\nabcde", "5")
            )
        );

        // 39. Word Ladder
        questionService.createQuestionWithTestCases(
            "Word Ladder",
            "A transformation sequence from word beginWord to word endWord using a dictionary wordList is a sequence of words beginWord -> s1 -> s2 -> ... -> sk such that every adjacent pair of words differs by a single letter. Return the number of words in the shortest transformation sequence from beginWord to endWord, or 0 if no such sequence exists.",
            Questions.Difficulty.HARD,
            List.of(
                new QuestionService.TestCaseInput("hit\ncog\nhot,dot,dog,lot,log,cog", "5"),
                new QuestionService.TestCaseInput("hit\ncog\nhot,dot,dog,lot,log", "0"),
                new QuestionService.TestCaseInput("a\nc\na,b,c", "2"),
                new QuestionService.TestCaseInput("hot\ndog\nhot,dog", "0"),
                new QuestionService.TestCaseInput("hit\ncog\nhit,hot,dot,dog,cog,lot,log", "5"),
                new QuestionService.TestCaseInput("a\nb\nb", "2"),
                new QuestionService.TestCaseInput("hot\ndog\nhot,dot,dog", "3"),
                new QuestionService.TestCaseInput("hit\ncog\nhot,dot,dog,cog", "4"),
                new QuestionService.TestCaseInput("qa\nsq\nsi,go,se,cm,so,ph,mt,db,mb,sb,kr,ln,tm,le,av,sm,ar,ci,ca,br,ti,ba,to,ra,fa,yo,ow,sn,ya,cr,po,fe,ho,ma,re,or,rn,au,ur,rh,sr,tc,lt,lo,as,fr,nb,yb,if,pb,ge,th,pm,rb,sh,co,ga,li,ha,hz,no,bi,di,hi,qi,pi,os,uh,wm,an,me,mo,na,la,st,er,sc,ne,mn,mi,am,ex,pt,io,be,fm,ta,tb,ni,mr,pa,he,lr,sq,ye", "0"),
                new QuestionService.TestCaseInput("hit\ncog\nhot,dot,dog,lot,log,cog", "5"),
                new QuestionService.TestCaseInput("hit\ncog\nhot,dot,dog,lot,log", "0"),
                new QuestionService.TestCaseInput("a\nc\na,b,c", "2"),
                new QuestionService.TestCaseInput("hot\ndog\nhot,dot,dog", "3"),
                new QuestionService.TestCaseInput("hit\ncog\nhot,dot,dog,cog", "4"),
                new QuestionService.TestCaseInput("hot\ncog\nhot,dot,dog,cog,lot,log", "4"),
                new QuestionService.TestCaseInput("red\ntax\nted,tex,red,tax,tad,den,rex,pee", "4")
            )
        );

        // 40. Serialize and Deserialize Binary Tree
        questionService.createQuestionWithTestCases(
            "Serialize and Deserialize Binary Tree",
            "Design an algorithm to serialize and deserialize a binary tree. You just need to ensure that a binary tree can be serialized to a string and this string can be deserialized to the original tree structure.",
            Questions.Difficulty.HARD,
            List.of(
                new QuestionService.TestCaseInput("[1,2,3,null,null,4,5]", "[1,2,3,null,null,4,5]"),
                new QuestionService.TestCaseInput("[]", "[]"),
                new QuestionService.TestCaseInput("[1]", "[1]"),
                new QuestionService.TestCaseInput("[1,2]", "[1,2]"),
                new QuestionService.TestCaseInput("[1,null,2]", "[1,null,2]"),
                new QuestionService.TestCaseInput("[1,2,3,null,null,4,5,6,7]", "[1,2,3,null,null,4,5,6,7]"),
                new QuestionService.TestCaseInput("[-1,0,1]", "[-1,0,1]"),
                new QuestionService.TestCaseInput("[5,4,7,3,null,2,null,-1,null,9]", "[5,4,7,3,null,2,null,-1,null,9]"),
                new QuestionService.TestCaseInput("[1,2,3,4,5,6,7,8,9,10,11,12,13,14,15]", "[1,2,3,4,5,6,7,8,9,10,11,12,13,14,15]")
            )
        );

        System.out.println("Seeded 11 HARD questions");
    }
}