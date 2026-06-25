package com.pavan;

import java.util.HashMap;
import java.util.Map;

//✅ 1. Goal of LRU Cache
//Design a data structure with:
//
//O(1) time complexity for both:
//
//get(key) – Return the value of the key if present, else -1.
//
//put(key, value) – Insert or update the key. Evict the least recently used if capacity is full.





//✅ 9. Time and Space Complexity
//Time Complexity:
//
//get and put: O(1) due to HashMap and Doubly Linked List.
//
//Space Complexity: O(N) where N = capacity.

public class LRUCache {

	
//Each cache item is stored in a Node:
//
//Holds the key and value.
//
//Has pointers to previous and next nodes for the doubly linked list.	
	
	private class Node{
		
		int key, value;
		Node prev, next;
		
		public Node(int key, int value) {
			this.key = key;
			this.value = value;
		}
		
		
	}
	
	
//	HashMap (cache) stores key → Node mappings for fast access (O(1)).
//
//	Doubly Linked List (via head, tail) tracks the usage order:
//
//	Most Recently Used node is right after head.
//
//	Least Recently Used node is just before tail.
//
//	We use dummy head and tail nodes to simplify insertion/removal logic.
	
	private final int capacity;
	private final Map<Integer, Node> cache;
	private Node head, tail;

	
//	✅ 4. Constructor
//
//	Initializes the cache with a given capacity.
//
//	Sets up the doubly linked list with dummy head and tail.
	public LRUCache(int capacity) {
		this.capacity = capacity;
		this.cache = new HashMap<>();
		
		head = new Node(0, 0);
		tail = new Node(0, 0);
	
		//Initially there are only 2 nodes in doubly linked list head and tail,
		//head pointing to tail and tail's previous node is head.
		head.next = tail;
		tail.prev = head;
	}
	
	
	
//	If the key isn't in the cache → return -1.
//
//	If found:
//
//	Remove the node from its current spot.
//
//	Re-insert it right after head to mark it as recently used.
//
//	Return the value.
	
	public int get(int key){
		
		if(!cache.containsKey(key))
			return -1;
		
		Node node = cache.get(key);
		remove(node);
		insertToHead(node);
		
		
		return node.value;
		
	}
	
	
//	If the key already exists, remove it.
//
//	If the cache is full, evict the least recently used node (before tail).
//
//	Create a new node and add it to the front (most recently used).
	
	public void put(int key, int value) {
		
		if(cache.containsKey(key))
			remove(cache.get(key));
		
		if(cache.size() == capacity) {
			Node lru = tail.prev;
			remove(lru);
		}
		
		Node newNode = new Node(key, value);
		insertToHead(newNode);
		
	}

	
//	Adds the node right after the dummy head, making it the most recently used.
	private void insertToHead(Node node) {
		cache.put(node.key, node);
		
		//Insert this node at start of previous
		//-----N0------N2------N3----
		//-----N0-----N1-----N2-----N3------
		
		
		//set next and prev for new node
		node.next = head.next;
		node.prev = head;
		
		//previous node of old next to head will be new node
		head.next.prev = node;
		//next of head will be new node
		head.next = node;
		
	}

	
//	Removes the node from both:
//
//		The doubly linked list.
//
//		The HashMap.
	private void remove(Node node) {
			
			//Remove node from tha cache i.e. hashmap
			cache.remove(node.key);
			
			// ----N1----N2-----N3
			//changed to
			//-----N1----N3
			
			
			// N2 is deleted N1 next points to N3 and N3 previous points to N1
			node.prev.next = node.next;
			tail.prev = node.prev;
		
	}
	
	public void printCache() {
		Node curr = head.next;
		while(curr != tail) {
			System.out.println("key is " + curr.key + " value is " + curr.value);
			curr = curr.next;
		}
	}
	
	

}
