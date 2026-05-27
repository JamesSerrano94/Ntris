This is a variation of tetris where you can play with pieces of n length. It is recommended that you play with 2<n<10 because the game starts by generating all the polyominos of length n in order to form a list of all the potential pieces, and this number scales factorially, so once you get into the double digits it takes a very long time for the computer to generate all possible combinations. 

The most difficult part of the problem was coming up with a function that could generate all possible permutations of polyform of length n. My solution was to come up with an NxN matrix of zeroes,with a zero being an unfilled space then come up with all possible permutations of N spaces filled out in that matrix, with 1 representing a square. I then heck if each permutation is strongly connected, if not, I remove it. I also check if it has been repeated anytime in the set. Obviously this is a very inefficient algorithm. Since then I learned of more efficent ways of generating all polyforms of length N but a challenge with this is that polyforms grow factorially, so no algorithm is going to be faster than O(N!). For the purpose of N-Tris I don't feel this is necessary as the game is already not playable at N=10 so there is no real need to go higher.

**Instructions**

Run java ntris [length]

<img width="375" height="601" alt="image" src="https://github.com/user-attachments/assets/b8f93fe7-67f3-4b73-8263-cd8b5c81ae43" />

