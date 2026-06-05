package com.huawei.classroom.student.h15;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class PrimeUtil {

	public PrimeUtil() {
	}

	public List<Long> getPrimeList(long start, long end, int threadCount) throws Exception {
		List<Long> allPrimes = new ArrayList<>();
		ExecutorService executor = Executors.newFixedThreadPool(threadCount);
		List<Future<List<Long>>> futures = new ArrayList<>();

		long range = (end - start) / threadCount;
		for (int i = 0; i < threadCount; i++) {
			long taskStart = start + i * range;
			long taskEnd = (i == threadCount - 1) ? end : start + (i + 1) * range;
			Callable<List<Long>> task = new PrimeTask(taskStart, taskEnd);
			futures.add(executor.submit(task));
		}

		for (Future<List<Long>> future : futures) {
			allPrimes.addAll(future.get());
		}

		executor.shutdown();
		Collections.sort(allPrimes);
		return allPrimes;
	}

	private static class PrimeTask implements Callable<List<Long>> {
		private long start;
		private long end;

		public PrimeTask(long start, long end) {
			this.start = start;
			this.end = end;
		}

		@Override
		public List<Long> call() {
			List<Long> primes = new ArrayList<>();
			for (long n = start; n < end; n++) {
				if (isPrime(n)) {
					primes.add(n);
				}
			}
			return primes;
		}

		private boolean isPrime(long n) {
			if (n < 2) {
				return false;
			}
			if (n == 2) {
				return true;
			}
			if (n % 2 == 0) {
				return false;
			}
			long sqrt = (long) Math.sqrt(n);
			for (long i = 3; i <= sqrt; i += 2) {
				if (n % i == 0) {
					return false;
				}
			}
			return true;
		}
	}
}
