package com.parrino.riccardo.reactor;

/* What's reactive programming? 
 * Asynchronous Programming Paradigm
 * Declarative Programming (describe what you should do, not how you should do)
 * Push based programming
 * Publisher-Subscriber Programming Model
 * What should i do OnNext(), OnError(), OnComplete() ?
 * 
 * Come from:
 * Iterable-Iterator pattern (pull based)
 * Observable-Observer pattern
 * 
 * Why use it?
 * Idle processes waste resource. Let's write non-blocking code.
 * 
 * Two first solution:
 * - Callback
 * - Future
 * 
 * Current solutions:
 * - Project Reactor
 * 
 * Main feature of Reactor:
 * - Operators: 
 * - Nothing happens until you subscribe()
 * - Backpressure: Publisher is publishing way too fast!!
 * - Cold sequence: Starts publishing from the beginning
 * - Hot sequence: Publish from now on
*/

public class BeforeAll {

    public static void callbackExample() {

    }

}
