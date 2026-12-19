package com.duowan.sword.core;

import com.duowan.sword.plugin.Issue;
import com.duowan.sword.plugin.s;

/* JADX INFO: loaded from: classes2.dex */
public class h implements com.duowan.sword.plugin.b<Issue> {
    public h() {
    }

    public void a(Issue r3) {
        s.b("LogIssueConsumer", "detect issue:" + r3.toString(), new Object[0]);
    }

    @Override // com.duowan.sword.plugin.b
    public /* bridge */ /* synthetic */ void accept(Issue r1) {
        a(r1);
    }
}
