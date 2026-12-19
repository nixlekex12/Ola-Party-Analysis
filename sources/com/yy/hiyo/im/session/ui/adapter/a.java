package com.yy.hiyo.im.session.ui.adapter;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.t;
import com.yy.hiyo.im.session.model.ChatSession;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class a extends c<ChatSession> {
    private Map<Integer, Integer> g;
    private InterfaceC1964a h;

    /* JADX INFO: renamed from: com.yy.hiyo.im.session.ui.adapter.a$a, reason: collision with other inner class name */
    public interface InterfaceC1964a {
        void a(View r1, ChatSession r2, int r3);
    }

    public a(t<List<ChatSession>> r1, Map<Integer, Integer> r2) {
        super(r1);
        HashMap r3 = new HashMap();
        this.g = r3;
        if (r2 == null) goto L6;
        r3.putAll(r2);
        return;
    }

    @Override // com.yy.hiyo.im.session.ui.adapter.c
    public Map<Integer, Integer> e() {
        return this.g;
    }

    @Override // com.yy.hiyo.im.session.ui.adapter.c
    public /* bridge */ /* synthetic */ void f(ViewDataBinding r1, e r2, int r3) {
        m(r1, (ChatSession) r2, r3);
    }

    public void m(ViewDataBinding r3, ChatSession r4, int r5) {
        r3.I(com.yy.hiyo.im.session.a.a, r4);
        r3.I(37, this.b);
        InterfaceC1964a r0 = this.h;
        if (r0 == null) goto L6;
        r0.a(r3.getRoot(), r4, r5);
        return;
    }

    public void n(InterfaceC1964a r1) {
        this.h = r1;
    }
}
