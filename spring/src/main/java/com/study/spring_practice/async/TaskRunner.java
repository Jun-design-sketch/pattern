package com.study.spring_practice.async;

import java.util.concurrent.Executor;

//構成要素と責任
//Runnable：何を実行するか
//TaskRunner：作業実行のリクエストを伝える
//Executor：いつ、どう実行するか
public class TaskRunner {

    private final Executor executor;

    // 依存性の注入（DI）：実行方式を外部から注入する
    public TaskRunner(Executor executor) {
        this.executor = executor;
    }

    // 委任（Delegation）：実行の処理はExecutorに
    public void run(Runnable task) {
        executor.execute(task);
    }
}