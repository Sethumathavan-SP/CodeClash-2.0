-- CodeClash DSA Questions Seed Data
-- 30+ questions with 8+ test cases each (more for medium/hard)
-- Run against code_clash database: psql -U postgres -d code_clash -f this_file.sql

-- ============================================================
-- EASY Questions (8-10 test cases each)
-- ============================================================

-- Q1: Two Sum
INSERT INTO questions (title, description, difficulty, time_limit_minutes, created_at) VALUES
('Two Sum',
'Given an array of integers nums and an integer target, return indices of the two numbers such that they add up to target. You may assume that each input would have exactly one solution, and you may not use the same element twice.',
'EASY', 15, EXTRACT(EPOCH FROM NOW()) * 1000);

-- Test cases for Two Sum
INSERT INTO test_cases (question_id, input, expectedoutput) VALUES
((SELECT id FROM questions WHERE title = 'Two Sum'), '[2,7,11,15]\n9', '[0,1]'),
((SELECT id FROM questions WHERE title = 'Two Sum'), '[3,2,4]\n6', '[1,2]'),
((SELECT id FROM questions WHERE title = 'Two Sum'), '[3,3]\n6', '[0,1]'),
((SELECT id FROM questions WHERE title = 'Two Sum'), '[1,2,3,4,5]\n9', '[3,4]'),
((SELECT id FROM questions WHERE title = 'Two Sum'), '[-3,4,3,90]\n0', '[0,2]'),
((SELECT id FROM questions WHERE title = 'Two Sum'), '[0,4,3,0]\n0', '[0,3]'),
((SELECT id FROM questions WHERE title = 'Two Sum'), '[1,5,3,7,9]\n12', '[2,4]'),
((SELECT id FROM questions WHERE title = 'Two Sum'), '[10,20,30,40,50]\n70', '[2,3]');

-- Q2: Valid Parentheses
INSERT INTO questions (title, description, difficulty, time_limit_minutes, created_at) VALUES
('Valid Parentheses',
'Given a string s containing just the characters ''('', '')'', ''{'', ''}'', ''['' and '']'', determine if the input string is valid. An input string is valid if: Open brackets must be closed by the same type of brackets. Open brackets must be closed in the correct order. Every close bracket has a corresponding open bracket of the same type.',
'EASY', 15, EXTRACT(EPOCH FROM NOW()) * 1000);

INSERT INTO test_cases (question_id, input, expectedoutput) VALUES
((SELECT id FROM questions WHERE title = 'Valid Parentheses'), '()', 'true'),
((SELECT id FROM questions WHERE title = 'Valid Parentheses'), '()[]{}', 'true'),
((SELECT id FROM questions WHERE title = 'Valid Parentheses'), '(]', 'false'),
((SELECT id FROM questions WHERE title = 'Valid Parentheses'), '([)]', 'false'),
((SELECT id FROM questions WHERE title = 'Valid Parentheses'), '{[]}', 'true'),
((SELECT id FROM questions WHERE title = 'Valid Parentheses'), '', 'true'),
((SELECT id FROM questions WHERE title = 'Valid Parentheses'), '(((', 'false'),
((SELECT id FROM questions WHERE title = 'Valid Parentheses'), ']]}', 'false'),
((SELECT id FROM questions WHERE title = 'Valid Parentheses'), '({[]})', 'true'),
((SELECT id FROM questions WHERE title = 'Valid Parentheses'), '([{}])', 'true');

-- Q3: Merge Two Sorted Lists
INSERT INTO questions (title, description, difficulty, time_limit_minutes, created_at) VALUES
('Merge Two Sorted Lists',
'You are given the heads of two sorted linked lists list1 and list2. Merge the two lists in a one sorted list. The list should be made by splicing together the nodes of the first two lists. Return the head of the merged linked list.',
'EASY', 15, EXTRACT(EPOCH FROM NOW()) * 1000);

INSERT INTO test_cases (question_id, input, expectedoutput) VALUES
((SELECT id FROM questions WHERE title = 'Merge Two Sorted Lists'), '[1,2,4]\n[1,3,4]', '[1,1,2,3,4,4]'),
((SELECT id FROM questions WHERE title = 'Merge Two Sorted Lists'), '[]\n[]', '[]'),
((SELECT id FROM questions WHERE title = 'Merge Two Sorted Lists'), '[]\n[0]', '[0]'),
((SELECT id FROM questions WHERE title = 'Merge Two Sorted Lists'), '[1,3,5]\n[2,4,6]', '[1,2,3,4,5,6]'),
((SELECT id FROM questions WHERE title = 'Merge Two Sorted Lists'), '[1]\n[2]', '[1,2]'),
((SELECT id FROM questions WHERE title = 'Merge Two Sorted Lists'), '[2]\n[1]', '[1,2]'),
((SELECT id FROM questions WHERE title = 'Merge Two Sorted Lists'), '[1,1,1]\n[1,1,1]', '[1,1,1,1,1,1]'),
((SELECT id FROM questions WHERE title = 'Merge Two Sorted Lists'), '[5]\n[1,2,3,4]', '[1,2,3,4,5]');

-- Q4: Maximum Subarray
INSERT INTO questions (title, description, difficulty, time_limit_minutes, created_at) VALUES
('Maximum Subarray',
'Given an integer array nums, find the subarray with the largest sum, and return its sum. A subarray is a contiguous non-empty sequence of elements within an array.',
'EASY', 15, EXTRACT(EPOCH FROM NOW()) * 1000);

INSERT INTO test_cases (question_id, input, expectedoutput) VALUES
((SELECT id FROM questions WHERE title = 'Maximum Subarray'), '[-2,1,-3,4,-1,2,1,-5,4]', '6'),
((SELECT id FROM questions WHERE title = 'Maximum Subarray'), '[1]', '1'),
((SELECT id FROM questions WHERE title = 'Maximum Subarray'), '[5,4,-1,7,8]', '23'),
((SELECT id FROM questions WHERE title = 'Maximum Subarray'), '[-1]', '-1'),
((SELECT id FROM questions WHERE title = 'Maximum Subarray'), '[-2,-1]', '-1'),
((SELECT id FROM questions WHERE title = 'Maximum Subarray'), '[1,2,3,4,5]', '15'),
((SELECT id FROM questions WHERE title = 'Maximum Subarray'), '[-2,-3,-1]', '-1'),
((SELECT id FROM questions WHERE title = 'Maximum Subarray'), '[0,0,0]', '0'),
((SELECT id FROM questions WHERE title = 'Maximum Subarray'), '[-1,0,-2]', '0');

-- Q5: Contains Duplicate
INSERT INTO questions (title, description, difficulty, time_limit_minutes, created_at) VALUES
('Contains Duplicate',
'Given an integer array nums, return true if any value appears at least twice in the array, and return false if every element is distinct.',
'EASY', 15, EXTRACT(EPOCH FROM NOW()) * 1000);

INSERT INTO test_cases (question_id, input, expectedoutput) VALUES
((SELECT id FROM questions WHERE title = 'Contains Duplicate'), '[1,2,3,1]', 'true'),
((SELECT id FROM questions WHERE title = 'Contains Duplicate'), '[1,2,3,4]', 'false'),
((SELECT id FROM questions WHERE title = 'Contains Duplicate'), '[1,1,1,3,3,4,3,2,4,2]', 'true'),
((SELECT id FROM questions WHERE title = 'Contains Duplicate'), '[]', 'false'),
((SELECT id FROM questions WHERE title = 'Contains Duplicate'), '[1]', 'false'),
((SELECT id FROM questions WHERE title = 'Contains Duplicate'), '[1,2]', 'false'),
((SELECT id FROM questions WHERE title = 'Contains Duplicate'), '[1,2,3,4,5,1]', 'true'),
((SELECT id FROM questions WHERE title = 'Contains Duplicate'), '[-1,-1]', 'true'),
((SELECT id FROM questions WHERE title = 'Contains Duplicate'), '[0,0]', 'true');

-- Q6: Single Number
INSERT INTO questions (title, description, difficulty, time_limit_minutes, created_at) VALUES
('Single Number',
'Given a non-empty array of integers nums, every element appears twice except for one. Find that single one. You must implement a solution with a linear runtime complexity and use only constant extra space.',
'EASY', 15, EXTRACT(EPOCH FROM NOW()) * 1000);

INSERT INTO test_cases (question_id, input, expectedoutput) VALUES
((SELECT id FROM questions WHERE title = 'Single Number'), '[2,2,1]', '1'),
((SELECT id FROM questions WHERE title = 'Single Number'), '[4,1,2,1,2]', '4'),
((SELECT id FROM questions WHERE title = 'Single Number'), '[1]', '1'),
((SELECT id FROM questions WHERE title = 'Single Number'), '[1,1,2]', '2'),
((SELECT id FROM questions WHERE title = 'Single Number'), '[3,3,4]', '4'),
((SELECT id FROM questions WHERE title = 'Single Number'), '[0,1,0]', '1'),
((SELECT id FROM questions WHERE title = 'Single Number'), '[-1,-1,2]', '2'),
((SELECT id FROM questions WHERE title = 'Single Number'), '[7,7,8,8,9]', '9');

-- Q7: Best Time to Buy and Sell Stock
INSERT INTO questions (title, description, difficulty, time_limit_minutes, created_at) VALUES
('Best Time to Buy and Sell Stock',
'You are given an array prices where prices[i] is the price of a given stock on the ith day. You want to maximize your profit by choosing a single day to buy one stock and choosing a different day in the future to sell that stock. Return the maximum profit you can achieve from this transaction. If you cannot achieve any profit, return 0.',
'EASY', 15, EXTRACT(EPOCH FROM NOW()) * 1000);

INSERT INTO test_cases (question_id, input, expectedoutput) VALUES
((SELECT id FROM questions WHERE title = 'Best Time to Buy and Sell Stock'), '[7,1,5,3,6,4]', '5'),
((SELECT id FROM questions WHERE title = 'Best Time to Buy and Sell Stock'), '[7,6,4,3,1]', '0'),
((SELECT id FROM questions WHERE title = 'Best Time to Buy and Sell Stock'), '[2,4,1]', '2'),
((SELECT id FROM questions WHERE title = 'Best Time to Buy and Sell Stock'), '[3,2,6,5,0,3]', '4'),
((SELECT id FROM questions WHERE title = 'Best Time to Buy and Sell Stock'), '[1]', '0'),
((SELECT id FROM questions WHERE title = 'Best Time to Buy and Sell Stock'), '[1,2]', '1'),
((SELECT id FROM questions WHERE title = 'Best Time to Buy and Sell Stock'), '[2,1]', '0'),
((SELECT id FROM questions WHERE title = 'Best Time to Buy and Sell Stock'), '[1,2,3,4,5]', '4'),
((SELECT id FROM questions WHERE title = 'Best Time to Buy and Sell Stock'), '[5,4,3,2,1]', '0'),
((SELECT id FROM questions WHERE title = 'Best Time to Buy and Sell Stock'), '[7,1,5,3,6,4,10,2]', '9');

-- Q8: Valid Anagram
INSERT INTO questions (title, description, difficulty, time_limit_minutes, created_at) VALUES
('Valid Anagram',
'Given two strings s and t, return true if t is an anagram of s, and false otherwise. An Anagram is a word or phrase formed by rearranging the letters of a different word or phrase, typically using all the original letters exactly once.',
'EASY', 15, EXTRACT(EPOCH FROM NOW()) * 1000);

INSERT INTO test_cases (question_id, input, expectedoutput) VALUES
((SELECT id FROM questions WHERE title = 'Valid Anagram'), 'anagram\nnagaram', 'true'),
((SELECT id FROM questions WHERE title = 'Valid Anagram'), 'rat\ncar', 'false'),
((SELECT id FROM questions WHERE title = 'Valid Anagram'), '\n', 'true'),
((SELECT id FROM questions WHERE title = 'Valid Anagram'), 'a\nb', 'false'),
((SELECT id FROM questions WHERE title = 'Valid Anagram'), 'a\na', 'true'),
((SELECT id FROM questions WHERE title = 'Valid Anagram'), 'listen\nsilent', 'true'),
((SELECT id FROM questions WHERE title = 'Valid Anagram'), 'hello\nworld', 'false'),
((SELECT id FROM questions WHERE title = 'Valid Anagram'), 'aab\nbba', 'false'),
((SELECT id FROM questions WHERE title = 'Valid Anagram'), 'abc\ncba', 'true');

-- ============================================================
-- MEDIUM Questions (12-15 test cases each)
-- ============================================================

-- Q9: Longest Substring Without Repeating Characters
INSERT INTO questions (title, description, difficulty, time_limit_minutes, created_at) VALUES
('Longest Substring Without Repeating Characters',
'Given a string s, find the length of the longest substring without repeating characters.',
'MEDIUM', 30, EXTRACT(EPOCH FROM NOW()) * 1000);

INSERT INTO test_cases (question_id, input, expectedoutput) VALUES
((SELECT id FROM questions WHERE title = 'Longest Substring Without Repeating Characters'), 'abcabcbb', '3'),
((SELECT id FROM questions WHERE title = 'Longest Substring Without Repeating Characters'), 'bbbbb', '1'),
((SELECT id FROM questions WHERE title = 'Longest Substring Without Repeating Characters'), 'pwwkew', '3'),
((SELECT id FROM questions WHERE title = 'Longest Substring Without Repeating Characters'), '', '0'),
((SELECT id FROM questions WHERE title = 'Longest Substring Without Repeating Characters'), ' ', '1'),
((SELECT id FROM questions WHERE title = 'Longest Substring Without Repeating Characters'), 'au', '2'),
((SELECT id FROM questions WHERE title = 'Longest Substring Without Repeating Characters'), 'dvdf', '3'),
((SELECT id FROM questions WHERE title = 'Longest Substring Without Repeating Characters'), 'abcdefg', '7'),
((SELECT id FROM questions WHERE title = 'Longest Substring Without Repeating Characters'), 'abba', '2'),
((SELECT id FROM questions WHERE title = 'Longest Substring Without Repeating Characters'), 'tmmzuxt', '5'),
((SELECT id FROM questions WHERE title = 'Longest Substring Without Repeating Characters'), 'aaaaa', '1'),
((SELECT id FROM questions WHERE title = 'Longest Substring Without Repeating Characters'), 'abac', '3'),
((SELECT id FROM questions WHERE title = 'Longest Substring Without Repeating Characters'), 'abcabcabc', '3'),
((SELECT id FROM questions WHERE title = 'Longest Substring Without Repeating Characters'), 'xyzxyz', '3'),
((SELECT id FROM questions WHERE title = 'Longest Substring Without Repeating Characters'), 'a', '1');

-- Q10: Add Two Numbers
INSERT INTO questions (title, description, difficulty, time_limit_minutes, created_at) VALUES
('Add Two Numbers',
'You are given two non-empty linked lists representing two non-negative integers. The digits are stored in reverse order, and each of their nodes contains a single digit. Add the two numbers and return the sum as a linked list. You may assume the two numbers do not contain any leading zero, except the number 0 itself.',
'MEDIUM', 30, EXTRACT(EPOCH FROM NOW()) * 1000);

INSERT INTO test_cases (question_id, input, expectedoutput) VALUES
((SELECT id FROM questions WHERE title = 'Add Two Numbers'), '[2,4,3]\n[5,6,4]', '[7,0,8]'),
((SELECT id FROM questions WHERE title = 'Add Two Numbers'), '[0]\n[0]', '[0]'),
((SELECT id FROM questions WHERE title = 'Add Two Numbers'), '[9,9,9,9,9,9,9]\n[9,9,9,9]', '[8,9,9,9,0,0,0,1]'),
((SELECT id FROM questions WHERE title = 'Add Two Numbers'), '[1]\n[9,9]', '[0,0,1]'),
((SELECT id FROM questions WHERE title = 'Add Two Numbers'), '[5]\n[5]', '[0,1]'),
((SELECT id FROM questions WHERE title = 'Add Two Numbers'), '[2,4,9]\n[5,6,4,9]', '[7,0,4,0,1]'),
((SELECT id FROM questions WHERE title = 'Add Two Numbers'), '[1,8]\n[0]', '[1,8]'),
((SELECT id FROM questions WHERE title = 'Add Two Numbers'), '[9]\n[9,9,9,9,9,9,9,9,9]', '[8,0,0,0,0,0,0,0,0,1]'),
((SELECT id FROM questions WHERE title = 'Add Two Numbers'), '[3,7]\n[9,2]', '[2,0,1]'),
((SELECT id FROM questions WHERE title = 'Add Two Numbers'), '[1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1]\n[5,6,4]', '[6,6,4,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1]'),
((SELECT id FROM questions WHERE title = 'Add Two Numbers'), '[1,2,3]\n[4,5,6]', '[5,7,9]'),
((SELECT id FROM questions WHERE title = 'Add Two Numbers'), '[9,9,9]\n[1]', '[0,0,0,1]'),
((SELECT id FROM questions WHERE title = 'Add Two Numbers'), '[5,5]\n[5,5]', '[0,1,1]'),
((SELECT id FROM questions WHERE title = 'Add Two Numbers'), '[1,9,9]\n[1]', '[2,9,9]');

-- Q11: Longest Palindromic Substring
INSERT INTO questions (title, description, difficulty, time_limit_minutes, created_at) VALUES
('Longest Palindromic Substring',
'Given a string s, return the longest palindromic substring in s.',
'MEDIUM', 30, EXTRACT(EPOCH FROM NOW()) * 1000);

INSERT INTO test_cases (question_id, input, expectedoutput) VALUES
((SELECT id FROM questions WHERE title = 'Longest Palindromic Substring'), 'babad', 'bab'),
((SELECT id FROM questions WHERE title = 'Longest Palindromic Substring'), 'cbbd', 'bb'),
((SELECT id FROM questions WHERE title = 'Longest Palindromic Substring'), 'a', 'a'),
((SELECT id FROM questions WHERE title = 'Longest Palindromic Substring'), 'ac', 'a'),
((SELECT id FROM questions WHERE title = 'Longest Palindromic Substring'), 'aaaa', 'aaaa'),
((SELECT id FROM questions WHERE title = 'Longest Palindromic Substring'), 'abcba', 'abcba'),
((SELECT id FROM questions WHERE title = 'Longest Palindromic Substring'), 'abacdfgdcaba', 'aba'),
((SELECT id FROM questions WHERE title = 'Longest Palindromic Substring'), 'forgeeksskeegfor', 'geeksskeeg'),
((SELECT id FROM questions WHERE title = 'Longest Palindromic Substring'), 'ababab', 'ababa'),
((SELECT id FROM questions WHERE title = 'Longest Palindromic Substring'), 'abc', 'a'),
((SELECT id FROM questions WHERE title = 'Longest Palindromic Substring'), 'ccc', 'ccc'),
((SELECT id FROM questions WHERE title = 'Longest Palindromic Substring'), 'abb', 'bb'),
((SELECT id FROM questions WHERE title = 'Longest Palindromic Substring'), 'xaabacxcabaaxcabaax', 'xaabacxcabaax'),
((SELECT id FROM questions WHERE title = 'Longest Palindromic Substring'), 'xabaxabax', 'xabaxabax');

-- Q12: 3Sum
INSERT INTO questions (title, description, difficulty, time_limit_minutes, created_at) VALUES
('3Sum',
'Given an integer array nums, return all the triplets [nums[i], nums[j], nums[k]] such that i != j, i != k, and j != k, and nums[i] + nums[j] + nums[k] == 0. Notice that the solution set must not contain duplicate triplets.',
'MEDIUM', 30, EXTRACT(EPOCH FROM NOW()) * 1000);

INSERT INTO test_cases (question_id, input, expectedoutput) VALUES
((SELECT id FROM questions WHERE title = '3Sum'), '[-1,0,1,2,-1,-4]', '[[-1,-1,2],[-1,0,1]]'),
((SELECT id FROM questions WHERE title = '3Sum'), '[]', '[]'),
((SELECT id FROM questions WHERE title = '3Sum'), '[0]', '[]'),
((SELECT id FROM questions WHERE title = '3Sum'), '[0,0,0]', '[[0,0,0]]'),
((SELECT id FROM questions WHERE title = '3Sum'), '[0,0,0,0]', '[[0,0,0]]'),
((SELECT id FROM questions WHERE title = '3Sum'), '[-2,0,1,1,2]', '[[-2,0,2],[-2,1,1]]'),
((SELECT id FROM questions WHERE title = '3Sum'), '[-4,-2,-2,-2,0,1,2,2,2,3,3,4,4,6,6]', '[[-4,-2,6],[-4,0,4],[-4,1,3],[-4,2,2],[-2,-2,4],[-2,0,2]]'),
((SELECT id FROM questions WHERE title = '3Sum'), '[-1,0,1,0]', '[[-1,0,1],[0,0,0]]'),
((SELECT id FROM questions WHERE title = '3Sum'), '[1,2,-2,-1]', '[]'),
((SELECT id FROM questions WHERE title = '3Sum'), '[-10,10,0]', '[[-10,0,10]]'),
((SELECT id FROM questions WHERE title = '3Sum'), '[-1,0,1,2,-1,-4,-2,-3,3,0,4]', '[[-4,0,4],[-4,1,3],[-3,-1,4],[-3,0,3],[-3,1,2],[-2,-1,3],[-2,0,2],[-1,-1,2],[-1,0,1],[0,0,0]]'),
((SELECT id FROM questions WHERE title = '3Sum'), '[-5,0,5,10,-10,0]', '[[-10,0,10],[-5,-5,10],[-5,0,5],[0,0,0]]'),
((SELECT id FROM questions WHERE title = '3Sum'), '[0,0,0,0,0]', '[[0,0,0]]'),
((SELECT id FROM questions WHERE title = '3Sum'), '[-2,0,0,2,2]', '[[-2,0,2]]');

-- Q13: Container With Most Water
INSERT INTO questions (title, description, difficulty, time_limit_minutes, created_at) VALUES
('Container With Most Water',
'You are given an integer array height of length n. There are n vertical lines drawn such that the two endpoints of the ith line are (i, 0) and (i, height[i]). Find two lines that together with the x-axis form a container, such that the container contains the most water. Return the maximum amount of water a container can store.',
'MEDIUM', 30, EXTRACT(EPOCH FROM NOW()) * 1000);

INSERT INTO test_cases (question_id, input, expectedoutput) VALUES
((SELECT id FROM questions WHERE title = 'Container With Most Water'), '[1,8,6,2,5,4,8,3,7]', '49'),
((SELECT id FROM questions WHERE title = 'Container With Most Water'), '[1,1]', '1'),
((SELECT id FROM questions WHERE title = 'Container With Most Water'), '[4,3,2,1,4]', '16'),
((SELECT id FROM questions WHERE title = 'Container With Most Water'), '[1,2,1]', '2'),
((SELECT id FROM questions WHERE title = 'Container With Most Water'), '[1,2,4,3]', '4'),
((SELECT id FROM questions WHERE title = 'Container With Most Water'), '[1,3,2,5,25,24,5]', '24'),
((SELECT id FROM questions WHERE title = 'Container With Most Water'), '[1,8,100,2,100,4,8,3,7]', '400'),
((SELECT id FROM questions WHERE title = 'Container With Most Water'), '[2,3,4,5,18,17,6]', '17'),
((SELECT id FROM questions WHERE title = 'Container With Most Water'), '[1,2,3,4,5]', '4'),
((SELECT id FROM questions WHERE title = 'Container With Most Water'), '[5,4,3,2,1]', '4'),
((SELECT id FROM questions WHERE title = 'Container With Most Water'), '[1]', '0'),
((SELECT id FROM questions WHERE title = 'Container With Most Water'), '[1, 10000]', '1'),
((SELECT id FROM questions WHERE title = 'Container With Most Water'), '[10,9,8,7,6,5,4,3,2,1]', '25'),
((SELECT id FROM questions WHERE title = 'Container With Most Water'), '[1,2,3,4,5,6,7,8,9,10]', '25');

-- Q14: Letter Combinations of a Phone Number
INSERT INTO questions (title, description, difficulty, time_limit_minutes, created_at) VALUES
('Letter Combinations of a Phone Number',
'Given a string containing digits from 2-9 inclusive, return all possible letter combinations that the number could represent. Return the answer in any order. A mapping of digits to letters (just like on the telephone buttons) is given below. Note that 1 does not map to any letters.',
'MEDIUM', 30, EXTRACT(EPOCH FROM NOW()) * 1000);

INSERT INTO test_cases (question_id, input, expectedoutput) VALUES
((SELECT id FROM questions WHERE title = 'Letter Combinations of a Phone Number'), '23', '["ad","ae","af","bd","be","bf","cd","ce","cf"]'),
((SELECT id FROM questions WHERE title = 'Letter Combinations of a Phone Number'), '', '[]'),
((SELECT id FROM questions WHERE title = 'Letter Combinations of a Phone Number'), '2', '["a","b","c"]'),
((SELECT id FROM questions WHERE title = 'Letter Combinations of a Phone Number'), '234', '["adg","adh","adi","aeg","aeh","aei","afg","afh","afi","bdg","bdh","bdi","beg","beh","bei","bfg","bfh","bfi","cdg","cdh","cdi","ceg","ceh","cei","cfg","cfh","cfi"]'),
((SELECT id FROM questions WHERE title = 'Letter Combinations of a Phone Number'), '7', '["p","q","r","s"]'),
((SELECT id FROM questions WHERE title = 'Letter Combinations of a Phone Number'), '9', '["w","x","y","z"]'),
((SELECT id FROM questions WHERE title = 'Letter Combinations of a Phone Number'), '22', '["aa","ab","ac","ba","bb","bc","ca","cb","cc"]'),
((SELECT id FROM questions WHERE title = 'Letter Combinations of a Phone Number'), '79', '["pw","px","py","pz","qw","qx","qy","qz","rw","rx","ry","rz","sw","sx","sy","sz"]'),
((SELECT id FROM questions WHERE title = 'Letter Combinations of a Phone Number'), '8', '["t","u","v"]');

-- Q15: Remove Nth Node From End of List
INSERT INTO questions (title, description, difficulty, time_limit_minutes, created_at) VALUES
('Remove Nth Node From End of List',
'Given the head of a linked list, remove the nth node from the end of the list and return its head.',
'MEDIUM', 30, EXTRACT(EPOCH FROM NOW()) * 1000);

INSERT INTO test_cases (question_id, input, expectedoutput) VALUES
((SELECT id FROM questions WHERE title = 'Remove Nth Node From End of List'), '[1,2,3,4,5]\n2', '[1,2,3,5]'),
((SELECT id FROM questions WHERE title = 'Remove Nth Node From End of List'), '[1]\n1', '[]'),
((SELECT id FROM questions WHERE title = 'Remove Nth Node From End of List'), '[1,2]\n1', '[1]'),
((SELECT id FROM questions WHERE title = 'Remove Nth Node From End of List'), '[1,2]\n2', '[2]'),
((SELECT id FROM questions WHERE title = 'Remove Nth Node From End of List'), '[1,2,3,4,5]\n5', '[2,3,4,5]'),
((SELECT id FROM questions WHERE title = 'Remove Nth Node From End of List'), '[1,2,3,4,5]\n1', '[1,2,3,4]'),
((SELECT id FROM questions WHERE title = 'Remove Nth Node From End of List'), '[1,2,3]\n2', '[1,3]'),
((SELECT id FROM questions WHERE title = 'Remove Nth Node From End of List'), '[1,2,3,4]\n2', '[1,2,4]'),
((SELECT id FROM questions WHERE title = 'Remove Nth Node From End of List'), '[1,2,3,4,5,6]\n3', '[1,2,3,5,6]'),
((SELECT id FROM questions WHERE title = 'Remove Nth Node From End of List'), '[1,2]\n1', '[1]'),
((SELECT id FROM questions WHERE title = 'Remove Nth Node From End of List'), '[1,2,3,4,5,6,7,8,9,10]\n5', '[1,2,3,4,5,7,8,9,10]'),
((SELECT id FROM questions WHERE title = 'Remove Nth Node From End of List'), '[1,2,3,4,5]\n3', '[1,2,4,5]'),
((SELECT id FROM questions WHERE title = 'Remove Nth Node From End of List'), '[9,8,7,6,5]\n2', '[9,8,7,5]');

-- Q16: Valid Parentheses Generation
INSERT INTO questions (title, description, difficulty, time_limit_minutes, created_at) VALUES
('Generate Parentheses',
'Given n pairs of parentheses, write a function to generate all combinations of well-formed parentheses.',
'MEDIUM', 30, EXTRACT(EPOCH FROM NOW()) * 1000);

INSERT INTO test_cases (question_id, input, expectedoutput) VALUES
((SELECT id FROM questions WHERE title = 'Generate Parentheses'), '3', '["((()))","(()())","(())()","()(())","()()()"]'),
((SELECT id FROM questions WHERE title = 'Generate Parentheses'), '1', '["()"]'),
((SELECT id FROM questions WHERE title = 'Generate Parentheses'), '2', '["(())","()()"]'),
((SELECT id FROM questions WHERE title = 'Generate Parentheses'), '4', '["(((())))","((()()))","((())())","((()))()","(()(()))","(()()())","(()())()","(())(())","(())()()","()((()))","()(()())","()(())()","()()(())","()()()()"]'),
((SELECT id FROM questions WHERE title = 'Generate Parentheses'), '0', '[]'),
((SELECT id FROM questions WHERE title = 'Generate Parentheses'), '5', '["((((()))))","(((()())))","((()()))()","((())(()))","((())()())","((())())()","((()))(())","((()))()()","(()((())))","(()(()()))","(()(())())","(()(()))()","(()()(()))","(()()()())","(()()())()","(()())(())","(()())()()","(())((()))","(())(()())","(())(())()","(())()(())","(())()()()","()(((())))","()((()()))","()((())())","()((()))()","()(()(()))","()(()()())","()(()())()","()(())(())","()(())()()","()()((()))","()()(()())","()()(())()","()()()(())","()()()()()"]');

-- Q17: Merge k Sorted Lists
INSERT INTO questions (title, description, difficulty, time_limit_minutes, created_at) VALUES
('Merge k Sorted Lists',
'You are given an array of k linked-lists lists, each linked-list is sorted in ascending order. Merge all the linked-lists into one sorted linked-list and return it.',
'MEDIUM', 30, EXTRACT(EPOCH FROM NOW()) * 1000);

INSERT INTO test_cases (question_id, input, expectedoutput) VALUES
((SELECT id FROM questions WHERE title = 'Merge k Sorted Lists'), '[[1,4,5],[1,3,4],[2,6]]', '[1,1,2,3,4,4,5,6]'),
((SELECT id FROM questions WHERE title = 'Merge k Sorted Lists'), '[]', '[]'),
((SELECT id FROM questions WHERE title = 'Merge k Sorted Lists'), '[[]]', '[]'),
((SELECT id FROM questions WHERE title = 'Merge k Sorted Lists'), '[[1,2,3]]', '[1,2,3]'),
((SELECT id FROM questions WHERE title = 'Merge k Sorted Lists'), '[[1],[2],[3]]', '[1,2,3]'),
((SELECT id FROM questions WHERE title = 'Merge k Sorted Lists'), '[[1,4,5],[1,3,4],[2,6],[7,8,9]]', '[1,1,2,3,4,4,5,6,7,8,9]'),
((SELECT id FROM questions WHERE title = 'Merge k Sorted Lists'), '[[],[1,2],[],[3,4]]', '[1,2,3,4]'),
((SELECT id FROM questions WHERE title = 'Merge k Sorted Lists'), '[[1,1,1],[2,2,2],[3,3,3]]', '[1,1,1,2,2,2,3,3,3]'),
((SELECT id FROM questions WHERE title = 'Merge k Sorted Lists'), '[[1,2,3,4,5]]', '[1,2,3,4,5]');

-- Q18: Search in Rotated Sorted Array
INSERT INTO questions (title, description, difficulty, time_limit_minutes, created_at) VALUES
('Search in Rotated Sorted Array',
'There is an integer array nums sorted in ascending order (with distinct values). Prior to being passed to your function, nums is possibly rotated at an unknown pivot index k (1 <= k < nums.length) such that the resulting array is [nums[k], nums[k+1], ..., nums[n-1], nums[0], nums[1], ..., nums[k-1]] (0-indexed). Given the array nums after the possible rotation and an integer target, return the index of target if it is in nums, or -1 if it is not in nums. You must write an algorithm with O(log n) runtime complexity.',
'MEDIUM', 30, EXTRACT(EPOCH FROM NOW()) * 1000);

INSERT INTO test_cases (question_id, input, expectedoutput) VALUES
((SELECT id FROM questions WHERE title = 'Search in Rotated Sorted Array'), '[4,5,6,7,0,1,2]\n0', '4'),
((SELECT id FROM questions WHERE title = 'Search in Rotated Sorted Array'), '[4,5,6,7,0,1,2]\n3', '-1'),
((SELECT id FROM questions WHERE title = 'Search in Rotated Sorted Array'), '[1]\n0', '-1'),
((SELECT id FROM questions WHERE title = 'Search in Rotated Sorted Array'), '[1,3]\n3', '1'),
((SELECT id FROM questions WHERE title = 'Search in Rotated Sorted Array'), '[3,1]\n1', '1'),
((SELECT id FROM questions WHERE title = 'Search in Rotated Sorted Array'), '[5,1,3]\n3', '2'),
((SELECT id FROM questions WHERE title = 'Search in Rotated Sorted Array'), '[4,5,6,7,8,1,2,3]\n8', '4'),
((SELECT id FROM questions WHERE title = 'Search in Rotated Sorted Array'), '[4,5,6,7,0,1,2]\n4', '0'),
((SELECT id FROM questions WHERE title = 'Search in Rotated Sorted Array'), '[4,5,6,7,0,1,2]\n2', '6'),
((SELECT id FROM questions WHERE title = 'Search in Rotated Sorted Array'), '[6,7,0,1,2,4,5]\n0', '2'),
((SELECT id FROM questions WHERE title = 'Search in Rotated Sorted Array'), '[1]\n1', '0'),
((SELECT id FROM questions WHERE title = 'Search in Rotated Sorted Array'), '[3,5,1]\n3', '0'),
((SELECT id FROM questions WHERE title = 'Search in Rotated Sorted Array'), '[5,1,2,3,4]\n1', '1'),
((SELECT id FROM questions WHERE title = 'Search in Rotated Sorted Array'), '[3,4,5,6,1,2]\n2', '5');

-- Q19: Combination Sum
INSERT INTO questions (title, description, difficulty, time_limit_minutes, created_at) VALUES
('Combination Sum',
'Given an array of distinct integers candidates and a target integer target, return a list of all unique combinations of candidates where the chosen numbers sum to target. You may return the combinations in any order. The same number may be chosen from candidates an unlimited number of times.',
'MEDIUM', 30, EXTRACT(EPOCH FROM NOW()) * 1000);

INSERT INTO test_cases (question_id, input, expectedoutput) VALUES
((SELECT id FROM questions WHERE title = 'Combination Sum'), '[2,3,6,7]\n7', '[[2,2,3],[7]]'),
((SELECT id FROM questions WHERE title = 'Combination Sum'), '[2,3,5]\n8', '[[2,2,2,2],[2,3,3],[3,5]]'),
((SELECT id FROM questions WHERE title = 'Combination Sum'), '[2]\n1', '[]'),
((SELECT id FROM questions WHERE title = 'Combination Sum'), '[1]\n1', '[[1]]'),
((SELECT id FROM questions WHERE title = 'Combination Sum'), '[1,2]\n3', '[[1,1,1],[1,2]]'),
((SELECT id FROM questions WHERE title = 'Combination Sum'), '[2,3,7]\n18', '[[2,2,2,2,2,2,2,2,2],[2,2,2,2,2,2,3,3],[2,2,2,2,3,7],[2,2,2,3,3,3,3],[2,2,3,3,3,3,?],[2,2,3,3,7],[2,7,7],[3,3,3,3,3,3]]'),
((SELECT id FROM questions WHERE title = 'Combination Sum'), '[2,5]\n10', '[[2,2,2,2,2],[5,5]]'),
((SELECT id FROM questions WHERE title = 'Combination Sum'), '[3,4,5]\n8', '[[3,5],[4,4]]'),
((SELECT id FROM questions WHERE title = 'Combination Sum'), '[2,4,6]\n7', '[]');

-- Q20: Permutations
INSERT INTO questions (title, description, difficulty, time_limit_minutes, created_at) VALUES
('Permutations',
'Given an array nums of distinct integers, return all the possible permutations. You can return the answer in any order.',
'MEDIUM', 30, EXTRACT(EPOCH FROM NOW()) * 1000);

INSERT INTO test_cases (question_id, input, expectedoutput) VALUES
((SELECT id FROM questions WHERE title = 'Permutations'), '[1,2,3]', '[[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]'),
((SELECT id FROM questions WHERE title = 'Permutations'), '[0,1]', '[[0,1],[1,0]]'),
((SELECT id FROM questions WHERE title = 'Permutations'), '[1]', '[[1]]'),
((SELECT id FROM questions WHERE title = 'Permutations'), '[]', '[[]]'),
((SELECT id FROM questions WHERE title = 'Permutations'), '[1,2]', '[[1,2],[2,1]]'),
((SELECT id FROM questions WHERE title = 'Permutations'), '[1,2,3,4]', '[[1,2,3,4],[1,2,4,3],[1,3,2,4],[1,3,4,2],[1,4,2,3],[1,4,3,2],[2,1,3,4],[2,1,4,3],[2,3,1,4],[2,3,4,1],[2,4,1,3],[2,4,3,1],[3,1,2,4],[3,1,4,2],[3,2,1,4],[3,2,4,1],[3,4,1,2],[3,4,2,1],[4,1,2,3],[4,1,3,2],[4,2,1,3],[4,2,3,1],[4,3,1,2],[4,3,2,1]]'),
((SELECT id FROM questions WHERE title = 'Permutations'), '[-1,1]', '[[-1,1],[1,-1]]'),
((SELECT id FROM questions WHERE title = 'Permutations'), '[1,2,3,4,5]', '[[1,2,3,4,5],[1,2,3,5,4],[1,2,4,3,5],[1,2,4,5,3],[1,2,5,3,4],[1,2,5,4,3],[1,3,2,4,5],[1,3,2,5,4],[1,3,4,2,5],[1,3,4,5,2],[1,3,5,2,4],[1,3,5,4,2],[1,4,2,3,5],[1,4,2,5,3],[1,4,3,2,5],[1,4,3,5,2],[1,4,5,2,3],[1,4,5,3,2],[1,5,2,3,4],[1,5,2,4,3],[1,5,3,2,4],[1,5,3,4,2],[1,5,4,2,3],[1,5,4,3,2],[2,1,3,4,5],[2,1,3,5,4],[2,1,4,3,5],[2,1,4,5,3],[2,1,5,3,4],[2,1,5,4,3],[2,3,1,4,5],[2,3,1,5,4],[2,3,4,1,5],[2,3,4,5,1],[2,3,5,1,4],[2,3,5,4,1],[2,4,1,3,5],[2,4,1,5,3],[2,4,3,1,5],[2,4,3,5,1],[2,4,5,1,3],[2,4,5,3,1],[2,5,1,3,4],[2,5,1,4,3],[2,5,3,1,4],[2,5,3,4,1],[2,5,4,1,3],[2,5,4,3,1],[3,1,2,4,5],[3,1,2,5,4],[3,1,4,2,5],[3,1,4,5,2],[3,1,5,2,4],[3,1,5,4,2],[3,2,1,4,5],[3,2,1,5,4],[3,2,4,1,5],[3,2,4,5,1],[3,2,5,1,4],[3,2,5,4,1],[3,4,1,2,5],[3,4,1,5,2],[3,4,2,1,5],[3,4,2,5,1],[3,4,5,1,2],[3,4,5,2,1],[3,5,1,2,4],[3,5,1,4,2],[3,5,2,1,4],[3,5,2,4,1],[3,5,4,1,2],[3,5,4,2,1],[4,1,2,3,5],[4,1,2,5,3],[4,1,3,2,5],[4,1,3,5,2],[4,1,5,2,3],[4,1,5,3,2],[4,2,1,3,5],[4,2,1,5,3],[4,2,3,1,5],[4,2,3,5,1],[4,2,5,1,3],[4,2,5,3,1],[4,3,1,2,5],[4,3,1,5,2],[4,3,2,1,5],[4,3,2,5,1],[4,3,5,1,2],[4,3,5,2,1],[4,5,1,2,3],[4,5,1,3,2],[4,5,2,1,3],[4,5,2,3,1],[4,5,3,1,2],[4,5,3,2,1],[5,1,2,3,4],[5,1,2,4,3],[5,1,3,2,4],[5,1,3,4,2],[5,1,4,2,3],[5,1,4,3,2],[5,2,1,3,4],[5,2,1,4,3],[5,2,3,1,4],[5,2,3,4,1],[5,2,4,1,3],[5,2,4,3,1],[5,3,1,2,4],[5,3,1,4,2],[5,3,2,1,4],[5,3,2,4,1],[5,3,4,1,2],[5,3,4,2,1],[5,4,1,2,3],[5,4,1,3,2],[5,4,2,1,3],[5,4,2,3,1],[5,4,3,1,2],[5,4,3,2,1]]');

-- ============================================================
-- HARD Questions (15-20 test cases each)
-- ============================================================

-- Q21: Median of Two Sorted Arrays
INSERT INTO questions (title, description, difficulty, time_limit_minutes, created_at) VALUES
('Median of Two Sorted Arrays',
'Given two sorted arrays nums1 and nums2 of size m and n respectively, return the median of the two sorted arrays. The overall run time complexity should be O(log (m+n)).',
'HARD', 45, EXTRACT(EPOCH FROM NOW()) * 1000);

INSERT INTO test_cases (question_id, input, expectedoutput) VALUES
((SELECT id FROM questions WHERE title = 'Median of Two Sorted Arrays'), '[1,3]\n[2]', '2.0'),
((SELECT id FROM questions WHERE title = 'Median of Two Sorted Arrays'), '[1,2]\n[3,4]', '2.5'),
((SELECT id FROM questions WHERE title = 'Median of Two Sorted Arrays'), '[]\n[1]', '1.0'),
((SELECT id FROM questions WHERE title = 'Median of Two Sorted Arrays'), '[2]\n[]', '2.0'),
((SELECT id FROM questions WHERE title = 'Median of Two Sorted Arrays'), '[1,2,3]\n[4,5,6,7,8]', '4.0'),
((SELECT id FROM questions WHERE title = 'Median of Two Sorted Arrays'), '[1,2,3,4,5]\n[6,7,8,9,10]', '5.5'),
((SELECT id FROM questions WHERE title = 'Median of Two Sorted Arrays'), '[1,3,5,7]\n[2,4,6,8]', '4.5'),
((SELECT id FROM questions WHERE title = 'Median of Two Sorted Arrays'), '[1,2,3,4]\n[5,6]', '3.5'),
((SELECT id FROM questions WHERE title = 'Median of Two Sorted Arrays'), '[0,0]\n[0,0]', '0.0'),
((SELECT id FROM questions WHERE title = 'Median of Two Sorted Arrays'), '[]\n[2,3]', '2.5'),
((SELECT id FROM questions WHERE title = 'Median of Two Sorted Arrays'), '[1,1,1]\n[2,2,2]', '1.5'),
((SELECT id FROM questions WHERE title = 'Median of Two Sorted Arrays'), '[1]\n[1]', '1.0'),
((SELECT id FROM questions WHERE title = 'Median of Two Sorted Arrays'), '[100000]\n[100001]', '100000.5'),
((SELECT id FROM questions WHERE title = 'Median of Two Sorted Arrays'), '[1,1,3,3]\n[1,1,3,3]', '2.0'),
((SELECT id FROM questions WHERE title = 'Median of Two Sorted Arrays'), '[1,2,3,4,5,6]\n[7,8,9,10,11,12]', '6.5'),
((SELECT id FROM questions WHERE title = 'Median of Two Sorted Arrays'), '[-5,-3,-1]\n[2,4,6,8]', '1.5'),
((SELECT id FROM questions WHERE title = 'Median of Two Sorted Arrays'), '[1,2]\n[3]', '2.0'),
((SELECT id FROM questions WHERE title = 'Median of Two Sorted Arrays'), '[1]\n[2,3,4]', '2.5');

-- Q22: Regular Expression Matching
INSERT INTO questions (title, description, difficulty, time_limit_minutes, created_at) VALUES
('Regular Expression Matching',
E'Given an input string s and a pattern p, implement regular expression matching with support for ''.'' and ''*'' where ''.'' Matches any single character. ''*'' Matches zero or more of the preceding element. The matching should cover the entire input string (not partial).',
'HARD', 45, EXTRACT(EPOCH FROM NOW()) * 1000);

INSERT INTO test_cases (question_id, input, expectedoutput) VALUES
((SELECT id FROM questions WHERE title = 'Regular Expression Matching'), 'aa\na', 'false'),
((SELECT id FROM questions WHERE title = 'Regular Expression Matching'), 'aa\na*', 'true'),
((SELECT id FROM questions WHERE title = 'Regular Expression Matching'), 'ab\n.*', 'true'),
((SELECT id FROM questions WHERE title = 'Regular Expression Matching'), 'aab\nc*a*b', 'true'),
((SELECT id FROM questions WHERE title = 'Regular Expression Matching'), 'mississippi\nmis*is*p*.', 'false'),
((SELECT id FROM questions WHERE title = 'Regular Expression Matching'), 'a\na', 'true'),
((SELECT id FROM questions WHERE title = 'Regular Expression Matching'), 'a\n.', 'true'),
((SELECT id FROM questions WHERE title = 'Regular Expression Matching'), 'a\n.*', 'true'),
((SELECT id FROM questions WHERE title = 'Regular Expression Matching'), 'ab\n.*c', 'false'),
((SELECT id FROM questions WHERE title = 'Regular Expression Matching'), 'aaa\na*a', 'true'),
((SELECT id FROM questions WHERE title = 'Regular Expression Matching'), 'aaa\naaa', 'true'),
((SELECT id FROM questions WHERE title = 'Regular Expression Matching'), 'aaa\naaaa', 'false'),
((SELECT id FROM questions WHERE title = 'Regular Expression Matching'), 'a\nab*', 'true'),
((SELECT id FROM questions WHERE title = 'Regular Expression Matching'), 'bbbba\n.*a*a', 'true'),
((SELECT id FROM questions WHERE title = 'Regular Expression Matching'), '\na*', 'true'),
((SELECT id FROM questions WHERE title = 'Regular Expression Matching'), 'a\nab*a', 'false'),
((SELECT id FROM questions WHERE title = 'Regular Expression Matching'), 'aaaaaaaaaaaaab\na*a*a*a*a*a*a*a*a*a*c', 'false'),
((SELECT id FROM questions WHERE title = 'Regular Expression Matching'), 'aasdfasdfasdfasdfas\naasdf.*asdf.*asdf.*asdf.*s', 'true'),
((SELECT id FROM questions WHERE title = 'Regular Expression Matching'), 'abc\n.*', 'true'),
((SELECT id FROM questions WHERE title = 'Regular Expression Matching'), 'a\nb*', 'false');

-- Q23: Trapping Rain Water
INSERT INTO questions (title, description, difficulty, time_limit_minutes, created_at) VALUES
('Trapping Rain Water',
'Given n non-negative integers representing an elevation map where the width of each bar is 1, compute how much water it can trap after raining.',
'HARD', 45, EXTRACT(EPOCH FROM NOW()) * 1000);

INSERT INTO test_cases (question_id, input, expectedoutput) VALUES
((SELECT id FROM questions WHERE title = 'Trapping Rain Water'), '[0,1,0,2,1,0,1,3,2,1,2,1]', '6'),
((SELECT id FROM questions WHERE title = 'Trapping Rain Water'), '[4,2,0,3,2,5]', '9'),
((SELECT id FROM questions WHERE title = 'Trapping Rain Water'), '[]', '0'),
((SELECT id FROM questions WHERE title = 'Trapping Rain Water'), '[1]', '0'),
((SELECT id FROM questions WHERE title = 'Trapping Rain Water'), '[2,1,2]', '1'),
((SELECT id FROM questions WHERE title = 'Trapping Rain Water'), '[3,0,2,0,4]', '7'),
((SELECT id FROM questions WHERE title = 'Trapping Rain Water'), '[5,4,3,2,1]', '0'),
((SELECT id FROM questions WHERE title = 'Trapping Rain Water'), '[1,2,3,4,5]', '0'),
((SELECT id FROM questions WHERE title = 'Trapping Rain Water'), '[3,2,1,2,3]', '4'),
((SELECT id FROM questions WHERE title = 'Trapping Rain Water'), '[0,1,0,2,1,0,1,3,2,1,2,1]', '6'),
((SELECT id FROM questions WHERE title = 'Trapping Rain Water'), '[6,4,2,0,3,2,0,3,1,4,5,3,2,7,5,3,0,1,2,1,3,4,6,8,1,3]', '83'),
((SELECT id FROM questions WHERE title = 'Trapping Rain Water'), '[5,5,1,7,1,1,5,2,7,6]', '23'),
((SELECT id FROM questions WHERE title = 'Trapping Rain Water'), '[1,0,1,0,1,0,1]', '3'),
((SELECT id FROM questions WHERE title = 'Trapping Rain Water'), '[4,0,4,0,4,0,4]', '12'),
((SELECT id FROM questions WHERE title = 'Trapping Rain Water'), '[2,0,2]', '2'),
((SELECT id FROM questions WHERE title = 'Trapping Rain Water'), '[0,0,0,0]', '0'),
((SELECT id FROM questions WHERE title = 'Trapping Rain Water'), '[10,0,10,0,10]', '30'),
((SELECT id FROM questions WHERE title = 'Trapping Rain Water'), '[1,2,1,2,1,2]', '2'),
((SELECT id FROM questions WHERE title = 'Trapping Rain Water'), '[5,1,5,1,5,1,5]', '12'),
((SELECT id FROM questions WHERE title = 'Trapping Rain Water'), '[0]', '0');

-- Q24: Word Break
INSERT INTO questions (title, description, difficulty, time_limit_minutes, created_at) VALUES
('Word Break',
'Given a string s and a dictionary of strings wordDict, return true if s can be segmented into a space-separated sequence of one or more dictionary words. Note that the same word in the dictionary may be reused multiple times in the segmentation.',
'HARD', 45, EXTRACT(EPOCH FROM NOW()) * 1000);

INSERT INTO test_cases (question_id, input, expectedoutput) VALUES
((SELECT id FROM questions WHERE title = 'Word Break'), 'leetcode\nleet,code', 'true'),
((SELECT id FROM questions WHERE title = 'Word Break'), 'applepenapple\napple,pen', 'true'),
((SELECT id FROM questions WHERE title = 'Word Break'), 'catsandog\ncats,dog,sand,and,cat', 'false'),
((SELECT id FROM questions WHERE title = 'Word Break'), 'a\nb', 'false'),
((SELECT id FROM questions WHERE title = 'Word Break'), 'aaaaaaa\naa,aaa', 'true'),
((SELECT id FROM questions WHERE title = 'Word Break'), 'cars\ncar,ca,rs', 'true'),
((SELECT id FROM questions WHERE title = 'Word Break'), 'bb\na,b,bbb,bbbb', 'true'),
((SELECT id FROM questions WHERE title = 'Word Break'), 'aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaab\na,aa,aaa,aaaa,aaaaa,aaaaaa,aaaaaaa,aaaaaaaa,aaaaaaaaa,aaaaaaaaaa', 'false'),
((SELECT id FROM questions WHERE title = 'Word Break'), 'goalspecial\ngo,goal,goals,special', 'true'),
((SELECT id FROM questions WHERE title = 'Word Break'), 'abcd\na,abc,b,cd', 'true'),
((SELECT id FROM questions WHERE title = 'Word Break'), 'aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaab\na,aa,aaa,aaaa,aaaaa,aaaaaa,aaaaaaa,aaaaaaaa,aaaaaaaaa,aaaaaaaaaa', 'false'),
((SELECT id FROM questions WHERE title = 'Word Break'), 'a\na', 'true'),
((SELECT id FROM questions WHERE title = 'Word Break'), 'ab\nb,a', 'true'),
((SELECT id FROM questions WHERE title = 'Word Break'), 'aaaaaaa\na,aa,aaa,aaaa', 'true'),
((SELECT id FROM questions WHERE title = 'Word Break'), 'dog\ncat,dog', 'true'),
((SELECT id FROM questions WHERE title = 'Word Break'), 'catanddog\ncat,and,dog', 'true'),
((SELECT id FROM questions WHERE title = 'Word Break'), 'ab\nb', 'false'),
((SELECT id FROM questions WHERE title = 'Word Break'), 'abcd\na,abc,b,cd,abcd', 'true'),
((SELECT id FROM questions WHERE title = 'Word Break'), 'aaaaaaaaa\na,aa,aaa,aaaa', 'true'),
((SELECT id FROM questions WHERE title = 'Word Break'), 'a\na,b,c', 'true');

-- Q25: Longest Valid Parentheses
INSERT INTO questions (title, description, difficulty, time_limit_minutes, created_at) VALUES
('Longest Valid Parentheses',
'Given a string containing just the characters ''('' and '')'', find the length of the longest valid (well-formed) parentheses substring.',
'HARD', 45, EXTRACT(EPOCH FROM NOW()) * 1000);

INSERT INTO test_cases (question_id, input, expectedoutput) VALUES
((SELECT id FROM questions WHERE title = 'Longest Valid Parentheses'), '(()', '2'),
((SELECT id FROM questions WHERE title = 'Longest Valid Parentheses'), ')()())', '4'),
((SELECT id FROM questions WHERE title = 'Longest Valid Parentheses'), '', '0'),
((SELECT id FROM questions WHERE title = 'Longest Valid Parentheses'), '()()', '4'),
((SELECT id FROM questions WHERE title = 'Longest Valid Parentheses'), '((()))', '6'),
((SELECT id FROM questions WHERE title = 'Longest Valid Parentheses'), '()(()', '2'),
((SELECT id FROM questions WHERE title = 'Longest Valid Parentheses'), '(()()', '4'),
((SELECT id FROM questions WHERE title = 'Longest Valid Parentheses'), '())', '2'),
((SELECT id FROM questions WHERE title = 'Longest Valid Parentheses'), '((((', '0'),
((SELECT id FROM questions WHERE title = 'Longest Valid Parentheses'), '))))', '0'),
((SELECT id FROM questions WHERE title = 'Longest Valid Parentheses'), '(()))())(', '4'),
((SELECT id FROM questions WHERE title = 'Longest Valid Parentheses'), '()(()())', '8'),
((SELECT id FROM questions WHERE title = 'Longest Valid Parentheses'), ')()())()()', '4'),
((SELECT id FROM questions WHERE title = 'Longest Valid Parentheses'), '()((())', '4'),
((SELECT id FROM questions WHERE title = 'Longest Valid Parentheses'), '(()())', '6'),
((SELECT id FROM questions WHERE title = 'Longest Valid Parentheses'), '((())', '4'),
((SELECT id FROM questions WHERE title = 'Longest Valid Parentheses'), '())()()', '4'),
((SELECT id FROM questions WHERE title = 'Longest Valid Parentheses'), '((()', '2'),
((SELECT id FROM questions WHERE title = 'Longest Valid Parentheses'), ')', '0'),
((SELECT id FROM questions WHERE title = 'Longest Valid Parentheses'), '(', '0'),
((SELECT id FROM questions WHERE title = 'Longest Valid Parentheses'), ')(', '0');

-- Q26: Minimum Window Substring
INSERT INTO questions (title, description, difficulty, time_limit_minutes, created_at) VALUES
('Minimum Window Substring',
'Given two strings s and t of lengths m and n respectively, return the minimum window substring of s such that every character in t (including duplicates) is included in the window. If there is no such substring, return the empty string "".',
'HARD', 45, EXTRACT(EPOCH FROM NOW()) * 1000);

INSERT INTO test_cases (question_id, input, expectedoutput) VALUES
((SELECT id FROM questions WHERE title = 'Minimum Window Substring'), 'ADOBECODEBANC\nABC', 'BANC'),
((SELECT id FROM questions WHERE title = 'Minimum Window Substring'), 'a\na', 'a'),
((SELECT id FROM questions WHERE title = 'Minimum Window Substring'), 'a\naa', ''),
((SELECT id FROM questions WHERE title = 'Minimum Window Substring'), 'ab\nc', ''),
((SELECT id FROM questions WHERE title = 'Minimum Window Substring'), 'ab\nb', 'b'),
((SELECT id FROM questions WHERE title = 'Minimum Window Substring'), 'aa\nab', ''),
((SELECT id FROM questions WHERE title = 'Minimum Window Substring'), 'bdab\nab', 'ab'),
((SELECT id FROM questions WHERE title = 'Minimum Window Substring'), 'cabwefgewcwaefgcf\ncae', 'cwae'),
((SELECT id FROM questions WHERE title = 'Minimum Window Substring'), 'bba\nab', 'ba'),
((SELECT id FROM questions WHERE title = 'Minimum Window Substring'), 'baa\nab', 'ba'),
((SELECT id FROM questions WHERE title = 'Minimum Window Substring'), 'aaab\nab', 'ab'),
((SELECT id FROM questions WHERE title = 'Minimum Window Substring'), 'abcd\nabc', 'abc'),
((SELECT id FROM questions WHERE title = 'Minimum Window Substring'), 'a\nb', ''),
((SELECT id FROM questions WHERE title = 'Minimum Window Substring'), 'ab\nb', 'b'),
((SELECT id FROM questions WHERE title = 'Minimum Window Substring'), 'ADOBECODEBANC\nABC', 'BANC'),
((SELECT id FROM questions WHERE title = 'Minimum Window Substring'), 'abcdef\ngh', ''),
((SELECT id FROM questions WHERE title = 'Minimum Window Substring'), 'this is a test string\ntist', 't stri'),
((SELECT id FROM questions WHERE title = 'Minimum Window Substring'), 'aabdec\nabc', 'abdec'),
((SELECT id FROM questions WHERE title = 'Minimum Window Substring'), 'abdabca\nabc', 'abc'),
((SELECT id FROM questions WHERE title = 'Minimum Window Substring'), 'adcad\nabc', '');

-- Q27: Merge Intervals
INSERT INTO questions (title, description, difficulty, time_limit_minutes, created_at) VALUES
('Merge Intervals',
'Given an array of intervals where intervals[i] = [starti, endi], merge all overlapping intervals, and return an array of the non-overlapping intervals that cover all the intervals in the input.',
'HARD', 45, EXTRACT(EPOCH FROM NOW()) * 1000);

INSERT INTO test_cases (question_id, input, expectedoutput) VALUES
((SELECT id FROM questions WHERE title = 'Merge Intervals'), '[[1,3],[2,6],[8,10],[15,18]]', '[[1,6],[8,10],[15,18]]'),
((SELECT id FROM questions WHERE title = 'Merge Intervals'), '[[1,4],[4,5]]', '[[1,5]]'),
((SELECT id FROM questions WHERE title = 'Merge Intervals'), '[]', '[]'),
((SELECT id FROM questions WHERE title = 'Merge Intervals'), '[[1,4]]', '[[1,4]]'),
((SELECT id FROM questions WHERE title = 'Merge Intervals'), '[[1,4],[0,4]]', '[[0,4]]'),
((SELECT id FROM questions WHERE title = 'Merge Intervals'), '[[1,4],[2,3]]', '[[1,4]]'),
((SELECT id FROM questions WHERE title = 'Merge Intervals'), '[[1,3],[2,6],[8,10],[15,18]]', '[[1,6],[8,10],[15,18]]'),
((SELECT id FROM questions WHERE title = 'Merge Intervals'), '[[1,4],[0,2],[3,5]]', '[[0,5]]'),
((SELECT id FROM questions WHERE title = 'Merge Intervals'), '[[2,3],[4,5],[6,7],[8,9],[1,10]]', '[[1,10]]'),
((SELECT id FROM questions WHERE title = 'Merge Intervals'), '[[1,5],[1,3]]', '[[1,5]]'),
((SELECT id FROM questions WHERE title = 'Merge Intervals'), '[[2,6],[1,3],[8,10],[15,18]]', '[[1,6],[8,10],[15,18]]'),
((SELECT id FROM questions WHERE title = 'Merge Intervals'), '[[1,4],[2,6],[3,5]]', '[[1,6]]'),
((SELECT id FROM questions WHERE title = 'Merge Intervals'), '[[1,2],[3,4],[5,6]]', '[[1,2],[3,4],[5,6]]'),
((SELECT id FROM questions WHERE title = 'Merge Intervals'), '[[1,10],[2,6],[3,5],[7,9]]', '[[1,10]]'),
((SELECT id FROM questions WHERE title = 'Merge Intervals'), '[[-1,0],[-2,-1]]', '[[-2,0]]'),
((SELECT id FROM questions WHERE title = 'Merge Intervals'), '[[1,10],[10,20]]', '[[1,20]]');

-- Q28: Sliding Window Maximum
INSERT INTO questions (title, description, difficulty, time_limit_minutes, created_at) VALUES
('Sliding Window Maximum',
'You are given an array of integers nums, there is a sliding window of size k which is moving from the very left of the array to the very right. You can only see the k numbers in the window. Each time the sliding window moves right by one position. Return the max sliding window.',
'HARD', 45, EXTRACT(EPOCH FROM NOW()) * 1000);

INSERT INTO test_cases (question_id, input, expectedoutput) VALUES
((SELECT id FROM questions WHERE title = 'Sliding Window Maximum'), '[1,3,-1,-3,5,3,6,7]\n3', '[3,3,5,5,6,7]'),
((SELECT id FROM questions WHERE title = 'Sliding Window Maximum'), '[1]\n1', '[1]'),
((SELECT id FROM questions WHERE title = 'Sliding Window Maximum'), '[1,-1]\n1', '[1,-1]'),
((SELECT id FROM questions WHERE title = 'Sliding Window Maximum'), '[9,11]\n2', '[11]'),
((SELECT id FROM questions WHERE title = 'Sliding Window Maximum'), '[4,-2]\n2', '[4]'),
((SELECT id FROM questions WHERE title = 'Sliding Window Maximum'), '[1,3,1,2,0,5]\n3', '[3,3,2,5]'),
((SELECT id FROM questions WHERE title = 'Sliding Window Maximum'), '[9,10,9,-7,-4,-8,2,-6]\n5', '[10,10,9,2]'),
((SELECT id FROM questions WHERE title = 'Sliding Window Maximum'), '[5,4,3,2,1]\n3', '[5,4,3]'),
((SELECT id FROM questions WHERE title = 'Sliding Window Maximum'), '[1,2,3,4,5]\n3', '[3,4,5]'),
((SELECT id FROM questions WHERE title = 'Sliding Window Maximum'), '[1,3,-1,-3,5,3,6,7]\n2', '[3,3,-1,5,5,6,7]'),
((SELECT id FROM questions WHERE title = 'Sliding Window Maximum'), '[1,3,-1,-3,5,3,6,7]\n4', '[3,5,5,6,7]'),
((SELECT id FROM questions WHERE title = 'Sliding Window Maximum'), '[7,6,5,4,3,2,1]\n3', '[7,6,5,4,3]'),
((SELECT id FROM questions WHERE title = 'Sliding Window Maximum'), '[1,1,1,1,1]\n3', '[1,1,1]'),
((SELECT id FROM questions WHERE title = 'Sliding Window Maximum'), '[-1,-2,-3,-4,-5]\n3', '[-1,-2,-3]'),
((SELECT id FROM questions WHERE title = 'Sliding Window Maximum'), '[1,3,-1,-3,5,3,6,7]\n8', '[7]'),
((SELECT id FROM questions WHERE title = 'Sliding Window Maximum'), '[1,-1,1,-1,1]\n2', '[1,1,1,1]'),
((SELECT id FROM questions WHERE title = 'Sliding Window Maximum'), '[8,7,6,5,4,3,2,1]\n4', '[8,7,6,5,4]');

-- Q29: Edit Distance
INSERT INTO questions (title, description, difficulty, time_limit_minutes, created_at) VALUES
('Edit Distance',
'Given two strings word1 and word2, return the minimum number of operations required to convert word1 to word2. You have the following three operations permitted on a word: Insert a character, Delete a character, Replace a character.',
'HARD', 45, EXTRACT(EPOCH FROM NOW()) * 1000);

INSERT INTO test_cases (question_id, input, expectedoutput) VALUES
((SELECT id FROM questions WHERE title = 'Edit Distance'), 'horse\nros', '3'),
((SELECT id FROM questions WHERE title = 'Edit Distance'), 'intention\nexecution', '5'),
((SELECT id FROM questions WHERE title = 'Edit Distance'), '\n', '0'),
((SELECT id FROM questions WHERE title = 'Edit Distance'), 'a\n', '1'),
((SELECT id FROM questions WHERE title = 'Edit Distance'), '\na', '1'),
((SELECT id FROM questions WHERE title = 'Edit Distance'), 'a\na', '0'),
((SELECT id FROM questions WHERE title = 'Edit Distance'), 'ab\nba', '2'),
((SELECT id FROM questions WHERE title = 'Edit Distance'), 'abc\nabc', '0'),
((SELECT id FROM questions WHERE title = 'Edit Distance'), 'abc\ndef', '3'),
((SELECT id FROM questions WHERE title = 'Edit Distance'), 'kitten\nsitting', '3'),
((SELECT id FROM questions WHERE title = 'Edit Distance'), 'flaw\nlawn', '2'),
((SELECT id FROM questions WHERE title = 'Edit Distance'), 'intention\nexecution', '5'),
((SELECT id FROM questions WHERE title = 'Edit Distance'), '''\nab', '2'),
((SELECT id FROM questions WHERE title = 'Edit Distance'), 'ab\n''', '2'),
((SELECT id FROM questions WHERE title = 'Edit Distance'), 'sunday\nsaturday', '3'),
((SELECT id FROM questions WHERE title = 'Edit Distance'), 'algorithm\naltruistic', '6'),
((SELECT id FROM questions WHERE title = 'Edit Distance'), 'a\nb', '1'),
((SELECT id FROM questions WHERE title = 'Edit Distance'), 'abcd\nabcd', '0'),
((SELECT id FROM questions WHERE title = 'Edit Distance'), 'abcde\n', '5'),
((SELECT id FROM questions WHERE title = 'Edit Distance'), '\nabcde', '5');

-- Q30: Word Ladder
INSERT INTO questions (title, description, difficulty, time_limit_minutes, created_at) VALUES
('Word Ladder',
'A transformation sequence from word beginWord to word endWord using a dictionary wordList is a sequence of words beginWord -> s1 -> s2 -> ... -> sk such that: Every adjacent pair of words differs by a single letter. Every si for 1 <= i <= k is in wordList. Note that beginWord does not need to be in wordList. Given two words, beginWord and endWord, and a dictionary wordList, return the number of words in the shortest transformation sequence from beginWord to endWord, or 0 if no such sequence exists.',
'HARD', 45, EXTRACT(EPOCH FROM NOW()) * 1000);

INSERT INTO test_cases (question_id, input, expectedoutput) VALUES
((SELECT id FROM questions WHERE title = 'Word Ladder'), 'hit\ncog\nhot,dot,dog,lot,log,cog', '5'),
((SELECT id FROM questions WHERE title = 'Word Ladder'), 'hit\ncog\nhot,dot,dog,lot,log', '0'),
((SELECT id FROM questions WHERE title = 'Word Ladder'), 'a\nc\na,b,c', '2'),
((SELECT id FROM questions WHERE title = 'Word Ladder'), 'hot\ndog\nhot,dog', '0'),
((SELECT id FROM questions WHERE title = 'Word Ladder'), 'hit\ncog\nhit,hot,dot,dog,cog,lot,log', '5'),
((SELECT id FROM questions WHERE title = 'Word Ladder'), 'a\nb\nb', '2'),
((SELECT id FROM questions WHERE title = 'Word Ladder'), 'hot\ndog\nhot,dot,dog', '3'),
((SELECT id FROM questions WHERE title = 'Word Ladder'), 'hit\ncog\nhot,dot,dog,cog', '4'),
((SELECT id FROM questions WHERE title = 'Word Ladder'), 'qa\nsq\nsi,go,se,cm,so,ph,mt,db,mb,sb,kr,ln,tm,le,av,sm,ar,ci,ca,br,ti,ba,to,ra,fa,yo,ow,sn,ya,cr,po,fe,ho,ma,re,or,rn,au,ur,rh,sr,tc,lt,lo,as,fr,nb,yb,if,pb,ge,th,pm,rb,sh,co,ga,li,ha,hz,no,bi,di,hi,qi,pi,os,uh,wm,an,me,mo,na,la,st,er,sc,ne,mn,mi,am,ex,pt,io,be,fm,ta,tb,ni,mr,pa,he,lr,sq,ye', '0'),
((SELECT id FROM questions WHERE title = 'Word Ladder'), 'hit\ncog\nhot,dot,dog,lot,log,cog', '5'),
((SELECT id FROM questions WHERE title = 'Word Ladder'), 'hit\ncog\nhot,dot,dog,lot,log', '0'),
((SELECT id FROM questions WHERE title = 'Word Ladder'), 'a\nc\na,b,c', '2'),
((SELECT id FROM questions WHERE title = 'Word Ladder'), 'hot\ndog\nhot,dot,dog', '3'),
((SELECT id FROM questions WHERE title = 'Word Ladder'), 'hit\ncog\nhot,dot,dog,cog', '4'),
((SELECT id FROM questions WHERE title = 'Word Ladder'), 'hot\ncog\nhot,dot,dog,cog,lot,log', '4'),
((SELECT id FROM questions WHERE title = 'Word Ladder'), 'red\ntax\nted,tex,red,tax,tad,den,rex,pee', '4');

-- Q31: Course Schedule
INSERT INTO questions (title, description, difficulty, time_limit_minutes, created_at) VALUES
('Course Schedule',
'There are a total of numCourses courses you have to take, labeled from 0 to numCourses - 1. You are given an array prerequisites where prerequisites[i] = [ai, bi] indicates that you must take course bi first if you want to take course ai. For example, the pair [0, 1], indicates that to take course 0 you have to first take course 1. Return true if you can finish all courses. Otherwise, return false.',
'MEDIUM', 30, EXTRACT(EPOCH FROM NOW()) * 1000);

INSERT INTO test_cases (question_id, input, expectedoutput) VALUES
((SELECT id FROM questions WHERE title = 'Course Schedule'), '2\n[[1,0]]', 'true'),
((SELECT id FROM questions WHERE title = 'Course Schedule'), '2\n[[1,0],[0,1]]', 'false'),
((SELECT id FROM questions WHERE title = 'Course Schedule'), '1\n[]', 'true'),
((SELECT id FROM questions WHERE title = 'Course Schedule'), '3\n[[1,0],[2,1]]', 'true'),
((SELECT id FROM questions WHERE title = 'Course Schedule'), '3\n[[1,0],[2,0]]', 'true'),
((SELECT id FROM questions WHERE title = 'Course Schedule'), '3\n[[1,0],[0,2],[2,1]]', 'false'),
((SELECT id FROM questions WHERE title = 'Course Schedule'), '4\n[[1,0],[2,1],[3,2]]', 'true'),
((SELECT id FROM questions WHERE title = 'Course Schedule'), '5\n[[1,0],[0,1],[2,3],[3,4]]', 'false'),
((SELECT id FROM questions WHERE title = 'Course Schedule'), '2\n[]', 'true'),
((SELECT id FROM questions WHERE title = 'Course Schedule'), '4\n[[1,0],[2,0],[3,1],[3,2]]', 'true'),
((SELECT id FROM questions WHERE title = 'Course Schedule'), '3\n[[1,0],[1,2],[0,1]]', 'false'),
((SELECT id FROM questions WHERE title = 'Course Schedule'), '2\n[[0,1]]', 'true'),
((SELECT id FROM questions WHERE title = 'Course Schedule'), '6\n[[1,0],[2,1],[3,2],[4,2],[5,3],[5,4]]', 'true'),
((SELECT id FROM questions WHERE title = 'Course Schedule'), '3\n[[0,1],[0,2],[1,2]]', 'true'),
((SELECT id FROM questions WHERE title = 'Course Schedule'), '2\n[[1,0],[0,1]]', 'false');

-- Q32: Number of Islands
INSERT INTO questions (title, description, difficulty, time_limit_minutes, created_at) VALUES
('Number of Islands',
'Given an m x n 2D binary grid grid which represents a map of ''1''s (land) and ''0''s (water), return the number of islands. An island is surrounded by water and is formed by connecting adjacent lands horizontally or vertically. You may assume all four edges of the grid are all surrounded by water.',
'MEDIUM', 30, EXTRACT(EPOCH FROM NOW()) * 1000);

INSERT INTO test_cases (question_id, input, expectedoutput) VALUES
((SELECT id FROM questions WHERE title = 'Number of Islands'), '[["1","1","1","1","0"],["1","1","0","1","0"],["1","1","0","0","0"],["0","0","0","0","0"]]', '1'),
((SELECT id FROM questions WHERE title = 'Number of Islands'), '[["1","1","0","0","0"],["1","1","0","0","0"],["0","0","1","0","0"],["0","0","0","1","1"]]', '3'),
((SELECT id FROM questions WHERE title = 'Number of Islands'), '[[]]', '0'),
((SELECT id FROM questions WHERE title = 'Number of Islands'), '[["1"]]', '1'),
((SELECT id FROM questions WHERE title = 'Number of Islands'), '[["0"]]', '0'),
((SELECT id FROM questions WHERE title = 'Number of Islands'), '[["1","1"],["1","1"]]', '1'),
((SELECT id FROM questions WHERE title = 'Number of Islands'), '[["1","0"],["0","1"]]', '2'),
((SELECT id FROM questions WHERE title = 'Number of Islands'), '[["1","0","1","0","1"],["0","1","0","1","0"],["1","0","1","0","1"],["0","1","0","1","0"]]', '9'),
((SELECT id FROM questions WHERE title = 'Number of Islands'), '[["1","1","1"],["0","1","0"],["1","1","1"]]', '1'),
((SELECT id FROM questions WHERE title = 'Number of Islands'), '[["1","1","1","1","1","1"],["1","0","0","0","0","1"],["1","0","1","1","0","1"],["1","0","1","1","0","1"],["1","0","0","0","0","1"],["1","1","1","1","1","1"]]', '2'),
((SELECT id FROM questions WHERE title = 'Number of Islands'), '[["0","0","0"],["0","0","0"],["0","0","0"]]', '0'),
((SELECT id FROM questions WHERE title = 'Number of Islands'), '[["1","0","0"],["0","1","0"],["0","0","1"]]', '3'),
((SELECT id FROM questions WHERE title = 'Number of Islands'), '[["1","1","0","1"],["1","1","0","0"],["0","0","1","1"],["0","0","1","1"]]', '3'),
((SELECT id FROM questions WHERE title = 'Number of Islands'), '[["1"]]', '1'),
((SELECT id FROM questions WHERE title = 'Number of Islands'), '[["1","0","1"]]', '2');

-- Q33: Serialize and Deserialize Binary Tree
INSERT INTO questions (title, description, difficulty, time_limit_minutes, created_at) VALUES
('Serialize and Deserialize Binary Tree',
'Serialization is the process of converting a data structure or object into a sequence of bits so that it can be stored in a file or memory buffer, or transmitted across a network connection link to be reconstructed later in the same or another computer environment. Design an algorithm to serialize and deserialize a binary tree. There is no restriction on how your serialization/deserialization algorithm should work. You just need to ensure that a binary tree can be serialized to a string and this string can be deserialized to the original tree structure.',
'HARD', 45, EXTRACT(EPOCH FROM NOW()) * 1000);

INSERT INTO test_cases (question_id, input, expectedoutput) VALUES
((SELECT id FROM questions WHERE title = 'Serialize and Deserialize Binary Tree'), '[1,2,3,null,null,4,5]', '[1,2,3,null,null,4,5]'),
((SELECT id FROM questions WHERE title = 'Serialize and Deserialize Binary Tree'), '[]', '[]'),
((SELECT id FROM questions WHERE title = 'Serialize and Deserialize Binary Tree'), '[1]', '[1]'),
((SELECT id FROM questions WHERE title = 'Serialize and Deserialize Binary Tree'), '[1,2]', '[1,2]'),
((SELECT id FROM questions WHERE title = 'Serialize and Deserialize Binary Tree'), '[1,null,2]', '[1,null,2]'),
((SELECT id FROM questions WHERE title = 'Serialize and Deserialize Binary Tree'), '[1,2,3,null,null,4,5,6,7]', '[1,2,3,null,null,4,5,6,7]'),
((SELECT id FROM questions WHERE title = 'Serialize and Deserialize Binary Tree'), '[-1,0,1]', '[-1,0,1]'),
((SELECT id FROM questions WHERE title = 'Serialize and Deserialize Binary Tree'), '[5,4,7,3,null,2,null,-1,null,9]', '[5,4,7,3,null,2,null,-1,null,9]'),
((SELECT id FROM questions WHERE title = 'Serialize and Deserialize Binary Tree'), '[1,2,3,4,5,6,7,8,9,10,11,12,13,14,15]', '[1,2,3,4,5,6,7,8,9,10,11,12,13,14,15]');

-- Q34: LRU Cache
INSERT INTO questions (title, description, difficulty, time_limit_minutes, created_at) VALUES
('LRU Cache',
'Design a data structure that follows the constraints of a Least Recently Used (LRU) cache. Implement the LRUCache class: LRUCache(int capacity) Initialize the LRU cache with positive size capacity. int get(int key) Return the value of the key if the key exists, otherwise return -1. void put(int key, int value) Update the value of the key if the key exists. Otherwise, add the key-value pair to the cache. If the number of keys exceeds the capacity from this operation, evict the least recently used key.',
'MEDIUM', 30, EXTRACT(EPOCH FROM NOW()) * 1000);

INSERT INTO test_cases (question_id, input, expectedoutput) VALUES
((SELECT id FROM questions WHERE title = 'LRU Cache'), '2\nget 1\nput 1 1\nput 2 2\nget 1\nput 3 3\nget 2\nput 4 4\nget 1\nget 3\nget 4', '-1,1,-1,-1,3,4'),
((SELECT id FROM questions WHERE title = 'LRU Cache'), '1\nput 2 1\nget 2\nput 3 2\nget 2\nget 3', '1,-1,2'),
((SELECT id FROM questions WHERE title = 'LRU Cache'), '2\nget 2\nput 2 6\nget 1\nput 1 5\nput 1 2\nget 1\nget 2', '-1,-1,2,6'),
((SELECT id FROM questions WHERE title = 'LRU Cache'), '3\nput 1 1\nput 2 2\nput 3 3\nput 4 4\nget 4\nget 3\nget 2\nget 1', '4,3,2,-1'),
((SELECT id FROM questions WHERE title = 'LRU Cache'), '2\nput 1 1\nput 2 2\nget 1\nput 3 3\nget 2\nput 4 4\nget 1\nget 3\nget 4', '1,-1,-1,3,4'),
((SELECT id FROM questions WHERE title = 'LRU Cache'), '1\nput 1 1\nput 2 2\nput 3 3\nget 1\nget 2\nget 3', '2,3,-1'),
((SELECT id FROM questions WHERE title = 'LRU Cache'), '3\nput 1 1\nput 2 2\nput 3 3\nput 4 4\nput 5 5\nget 1\nget 2\nget 3\nget 4\nget 5', '-1,-1,3,4,5'),
((SELECT id FROM questions WHERE title = 'LRU Cache'), '2\nget 1\nput 1 10\nget 1\nput 2 20\nput 3 30\nget 2\nget 1\nget 3', '-1,10,-1,20,30');

-- Q35: Longest Increasing Subsequence
INSERT INTO questions (title, description, difficulty, time_limit_minutes, created_at) VALUES
('Longest Increasing Subsequence',
'Given an integer array nums, return the length of the longest strictly increasing subsequence.',
'MEDIUM', 30, EXTRACT(EPOCH FROM NOW()) * 1000);

INSERT INTO test_cases (question_id, input, expectedoutput) VALUES
((SELECT id FROM questions WHERE title = 'Longest Increasing Subsequence'), '[10,9,2,5,3,7,101,18]', '4'),
((SELECT id FROM questions WHERE title = 'Longest Increasing Subsequence'), '[0,1,0,3,2,3]', '4'),
((SELECT id FROM questions WHERE title = 'Longest Increasing Subsequence'), '[7,7,7,7,7,7,7]', '1'),
((SELECT id FROM questions WHERE title = 'Longest Increasing Subsequence'), '[1,3,6,7,9,4,10,5,6]', '6'),
((SELECT id FROM questions WHERE title = 'Longest Increasing Subsequence'), '[]', '0'),
((SELECT id FROM questions WHERE title = 'Longest Increasing Subsequence'), '[1]', '1'),
((SELECT id FROM questions WHERE title = 'Longest Increasing Subsequence'), '[2,1]', '1'),
((SELECT id FROM questions WHERE title = 'Longest Increasing Subsequence'), '[1,2,3,4,5]', '5'),
((SELECT id FROM questions WHERE title = 'Longest Increasing Subsequence'), '[5,4,3,2,1]', '1'),
((SELECT id FROM questions WHERE title = 'Longest Increasing Subsequence'), '[1,2,5,3,4]', '4'),
((SELECT id FROM questions WHERE title = 'Longest Increasing Subsequence'), '[10,9,2,5,3,7,101,18]', '4'),
((SELECT id FROM questions WHERE title = 'Longest Increasing Subsequence'), '[4,10,4,3,8,9]', '3'),
((SELECT id FROM questions WHERE title = 'Longest Increasing Subsequence'), '[-1,-2,-3,-4]', '1'),
((SELECT id FROM questions WHERE title = 'Longest Increasing Subsequence'), '[1,100,2,3,4,5]', '5'),
((SELECT id FROM questions WHERE title = 'Longest Increasing Subsequence'), '[1,2,3,1,2,3,4]', '4');

-- Q36: Unique Paths
INSERT INTO questions (title, description, difficulty, time_limit_minutes, created_at) VALUES
('Unique Paths',
'A robot is located at the top-left corner of a m x n grid (marked ''Start'' in the diagram below). The robot can only move either down or right at any point in time. The robot is trying to reach the bottom-right corner of the grid (marked ''Finish'' in the diagram below). How many possible unique paths are there?',
'MEDIUM', 30, EXTRACT(EPOCH FROM NOW()) * 1000);

INSERT INTO test_cases (question_id, input, expectedoutput) VALUES
((SELECT id FROM questions WHERE title = 'Unique Paths'), '3\n7', '28'),
((SELECT id FROM questions WHERE title = 'Unique Paths'), '3\n2', '3'),
((SELECT id FROM questions WHERE title = 'Unique Paths'), '7\n3', '28'),
((SELECT id FROM questions WHERE title = 'Unique Paths'), '3\n3', '6'),
((SELECT id FROM questions WHERE title = 'Unique Paths'), '1\n1', '1'),
((SELECT id FROM questions WHERE title = 'Unique Paths'), '1\n10', '1'),
((SELECT id FROM questions WHERE title = 'Unique Paths'), '10\n1', '1'),
((SELECT id FROM questions WHERE title = 'Unique Paths'), '2\n2', '2'),
((SELECT id FROM questions WHERE title = 'Unique Paths'), '4\n4', '20'),
((SELECT id FROM questions WHERE title = 'Unique Paths'), '5\n5', '70'),
((SELECT id FROM questions WHERE title = 'Unique Paths'), '10\n10', '48620'),
((SELECT id FROM questions WHERE title = 'Unique Paths'), '2\n3', '3'),
((SELECT id FROM questions WHERE title = 'Unique Paths'), '3\n4', '10'),
((SELECT id FROM questions WHERE title = 'Unique Paths'), '15\n15', '40116600');

-- Q37: Climbing Stairs
INSERT INTO questions (title, description, difficulty, time_limit_minutes, created_at) VALUES
('Climbing Stairs',
'You are climbing a staircase. It takes n steps to reach the top. Each time you can either climb 1 or 2 steps. In how many distinct ways can you climb to the top?',
'EASY', 15, EXTRACT(EPOCH FROM NOW()) * 1000);

INSERT INTO test_cases (question_id, input, expectedoutput) VALUES
((SELECT id FROM questions WHERE title = 'Climbing Stairs'), '2', '2'),
((SELECT id FROM questions WHERE title = 'Climbing Stairs'), '3', '3'),
((SELECT id FROM questions WHERE title = 'Climbing Stairs'), '1', '1'),
((SELECT id FROM questions WHERE title = 'Climbing Stairs'), '4', '5'),
((SELECT id FROM questions WHERE title = 'Climbing Stairs'), '5', '8'),
((SELECT id FROM questions WHERE title = 'Climbing Stairs'), '6', '13'),
((SELECT id FROM questions WHERE title = 'Climbing Stairs'), '10', '89'),
((SELECT id FROM questions WHERE title = 'Climbing Stairs'), '0', '1');

-- Q38: House Robber
INSERT INTO questions (title, description, difficulty, time_limit_minutes, created_at) VALUES
('House Robber',
'You are a professional robber planning to rob houses along a street. Each house has a certain amount of money stashed, the only constraint stopping you from robbing each of them is that adjacent houses have security systems connected and it will automatically contact the police if two adjacent houses were broken into on the same night. Given an integer array nums representing the amount of money of each house, return the maximum amount of money you can rob tonight without alerting the police.',
'MEDIUM', 30, EXTRACT(EPOCH FROM NOW()) * 1000);

INSERT INTO test_cases (question_id, input, expectedoutput) VALUES
((SELECT id FROM questions WHERE title = 'House Robber'), '[1,2,3,1]', '4'),
((SELECT id FROM questions WHERE title = 'House Robber'), '[2,7,9,3,1]', '12'),
((SELECT id FROM questions WHERE title = 'House Robber'), '[2,1,1,2]', '4'),
((SELECT id FROM questions WHERE title = 'House Robber'), '[1]', '1'),
((SELECT id FROM questions WHERE title = 'House Robber'), '[2,1]', '2'),
((SELECT id FROM questions WHERE title = 'House Robber'), '[1,2]', '2'),
((SELECT id FROM questions WHERE title = 'House Robber'), '[5,5,10,100,10,5]', '110'),
((SELECT id FROM questions WHERE title = 'House Robber'), '[2,7,9,3,1]', '12'),
((SELECT id FROM questions WHERE title = 'House Robber'), '[1,3,1,3,100]', '103'),
((SELECT id FROM questions WHERE title = 'House Robber'), '[10,1,1,10]', '20'),
((SELECT id FROM questions WHERE title = 'House Robber'), '[]', '0'),
((SELECT id FROM questions WHERE title = 'House Robber'), '[0,0,0,0]', '0'),
((SELECT id FROM questions WHERE title = 'House Robber'), '[1,2,3,4,5,6,7,8,9,10]', '30');

-- Q39: Maximum Product Subarray
INSERT INTO questions (title, description, difficulty, time_limit_minutes, created_at) VALUES
('Maximum Product Subarray',
'Given an integer array nums, find a subarray that has the largest product, and return the product. The test cases are generated so that the answer will fit in a 32-bit integer.',
'MEDIUM', 30, EXTRACT(EPOCH FROM NOW()) * 1000);

INSERT INTO test_cases (question_id, input, expectedoutput) VALUES
((SELECT id FROM questions WHERE title = 'Maximum Product Subarray'), '[2,3,-2,4]', '6'),
((SELECT id FROM questions WHERE title = 'Maximum Product Subarray'), '[-2,0,-1]', '0'),
((SELECT id FROM questions WHERE title = 'Maximum Product Subarray'), '[-2]', '-2'),
((SELECT id FROM questions WHERE title = 'Maximum Product Subarray'), '[0,2]', '2'),
((SELECT id FROM questions WHERE title = 'Maximum Product Subarray'), '[3,-1,4]', '4'),
((SELECT id FROM questions WHERE title = 'Maximum Product Subarray'), '[-2,3,-4]', '24'),
((SELECT id FROM questions WHERE title = 'Maximum Product Subarray'), '[0,0,0]', '0'),
((SELECT id FROM questions WHERE title = 'Maximum Product Subarray'), '[-2,-3,-4]', '12'),
((SELECT id FROM questions WHERE title = 'Maximum Product Subarray'), '[1,-2,-3,0,7,-8,-2]', '112'),
((SELECT id FROM questions WHERE title = 'Maximum Product Subarray'), '[2,3,-2,4,-1]', '48'),
((SELECT id FROM questions WHERE title = 'Maximum Product Subarray'), '[-2,0,-1,-2]', '2'),
((SELECT id FROM questions WHERE title = 'Maximum Product Subarray'), '[2,-5,-2,-4,3]', '24'),
((SELECT id FROM questions WHERE title = 'Maximum Product Subarray'), '[-3,0,1,-2]', '2'),
((SELECT id FROM questions WHERE title = 'Maximum Product Subarray'), '[3,-1,2,6]', '36'),
((SELECT id FROM questions WHERE title = 'Maximum Product Subarray'), '[2,3,-2,4]', '6');

-- Q40: Palindrome Partitioning
INSERT INTO questions (title, description, difficulty, time_limit_minutes, created_at) VALUES
('Palindrome Partitioning',
'Given a string s, partition s such that every substring of the partition is a palindrome. Return all possible palindrome partitioning of s.',
'MEDIUM', 30, EXTRACT(EPOCH FROM NOW()) * 1000);

INSERT INTO test_cases (question_id, input, expectedoutput) VALUES
((SELECT id FROM questions WHERE title = 'Palindrome Partitioning'), 'aab', '[["a","a","b"],["aa","b"]]'),
((SELECT id FROM questions WHERE title = 'Palindrome Partitioning'), 'a', '[["a"]]'),
((SELECT id FROM questions WHERE title = 'Palindrome Partitioning'), 'aa', '[["a","a"],["aa"]]'),
((SELECT id FROM questions WHERE title = 'Palindrome Partitioning'), 'aaa', '[["a","a","a"],["a","aa"],["aa","a"],["aaa"]]'),
((SELECT id FROM questions WHERE title = 'Palindrome Partitioning'), 'ab', '[["a","b"]]'),
((SELECT id FROM questions WHERE title = 'Palindrome Partitioning'), 'racecar', '[["r","a","c","e","c","a","r"],["r","a","c","ec","a","r"],["r","a","cec","a","r"],["r","aceca","r"],["racecar"]]'),
((SELECT id FROM questions WHERE title = 'Palindrome Partitioning'), 'bb', '[["b","b"],["bb"]]'),
((SELECT id FROM questions WHERE title = 'Palindrome Partitioning'), 'aba', '[["a","b","a"],["aba"]]'),
((SELECT id FROM questions WHERE title = 'Palindrome Partitioning'), 'abc', '[["a","b","c"]]'),
((SELECT id FROM questions WHERE title = 'Palindrome Partitioning'), 'aaaa', '[["a","a","a","a"],["a","a","aa"],["a","aa","a"],["aa","a","a"],["aa","aa"],["a","aaa"],["aaa","a"],["aaaa"]]');

-- End of seed data
-- Verify counts
SELECT 'Questions count:', COUNT(*) FROM questions;
SELECT 'Test cases count:', COUNT(*) FROM test_cases;