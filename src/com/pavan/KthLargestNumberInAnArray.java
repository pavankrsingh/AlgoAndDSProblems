package com.pavan;

import java.util.Arrays;
import java.util.PriorityQueue;



//✅ Approach: Min Heap (PriorityQueue)
//Maintain a min-heap of size k.
//
//Iterate through the array:
//
//Add elements to the heap.
//
//If heap size > k, remove the smallest (top of the min-heap).
//
//At the end, the top of the heap is the Kth largest element.

public class KthLargestNumberInAnArray {



	//	🧠 Time & Space Complexity
	//	Time: O(N log K) – each insertion/removal in the heap takes log K time.
	//
	//	Space: O(K) – size of the heap.

	



	public static void main(String[] args) {

		int[] nums = {3, 2, 1, 5, 6, 4};
		int k = 4;

		int result = findKthLargestElement(nums, k);

		System.out.println(k + "th Largest Number is " + result);


		Arrays.sort(nums);
		System.out.println(k + "th Largest number using array.sort is " + nums[nums.length - k]);
		
		
		runGenralUseCasesOfPriorityQueue();
	}


	private static void runGenralUseCasesOfPriorityQueue() {
		
	    PriorityQueue<Integer> pq = new PriorityQueue<>();

        pq.offer(10);
        pq.offer(5);
        pq.offer(20);

        System.out.println(pq.poll()); // 5 (smallest)
        System.out.println(pq.poll()); // 10
        System.out.println(pq.poll()); // 20
		
	}


	//	A PriorityQueue in Java is a special type of queue where elements are ordered based on their priority. Unlike a regular queue (FIFO – first in, first out), in a priority queue, the element with the highest or lowest priority is always served first.
	//
	//	✅ Key Features of PriorityQueue in Java
	//	Part of the java.util package.
	//
	//	By default, it's a Min Heap:
	//
	//	The smallest element has the highest priority and comes out first.
	//
	//	You can make it a Max Heap by providing a custom comparator.


	private static int findKthLargestElement(int[] nums, int k) {

		PriorityQueue<Integer> minHeap = new PriorityQueue<Integer>();

		System.out.println("minHeap initial size " + minHeap.size());
		
		for(int num : nums) {

			minHeap.offer(num);
			
			System.out.println("minHeap after addition of number " + num + " is : " + minHeap + " size is " + minHeap.size());

			if(minHeap.size() > k) {
				System.out.println("minHeap size " + minHeap.size() + " is greater than k=" + k + " so removing the smallest element");
				minHeap.poll(); //Remove the smallest Element
				System.out.println("minHeap after removal is : " + minHeap + " size is " + minHeap.size());
			}
		}

		//As heap only contains k largest numbers, first element in minHeap (i.e. smallest) is the kth largest number
		return minHeap.peek();
	}


	//	By default, PriorityQueue keeps the lowest value at the head (Min Heap).
	//
	//	🔹 Custom Comparator (Max Heap)
	//	PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a, b) -> b - a);
	//	Now the largest number comes out first.
	
	
	
//	✅ Common Methods
//	Method	Description
//	offer(e)	Inserts element e
//	poll()	Retrieves and removes the head
//	peek()	Retrieves but does not remove
//	size()	Returns number of elements
//	isEmpty()	Checks if the queue is empty
//
//	🧠 Internal Working
//	Implemented using a binary heap.
//
//	Every time you insert (offer) or remove (poll) an element, it reorganizes the elements to maintain the heap order.
//
//	Time complexity for offer and poll: O(log N)

}
