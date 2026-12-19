package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
abstract class Action<T> {
    boolean cancelled;
    final Drawable errorDrawable;
    final int errorResId;
    final String key;
    final int memoryPolicy;
    final int networkPolicy;
    final boolean noFade;
    final Picasso picasso;
    final Request request;
    final Object tag;
    final WeakReference<T> target;
    boolean willReplay;

    static class RequestWeakReference<M> extends WeakReference<M> {
        final Action action;

        RequestWeakReference(Action r1, M r2, ReferenceQueue<? super M> r3) {
            super(r2, r3);
            this.action = r1;
        }
    }

    Action(Picasso r1, T r2, Request r3, int r4, int r5, int r6, Drawable r7, String r8, Object r9, boolean r10) {
        this.picasso = r1;
        this.request = r3;
        if (r2 != null) goto L5;
        RequestWeakReference r11 = null;
    L6:
        this.target = r11;
        this.memoryPolicy = r4;
        this.networkPolicy = r5;
        this.noFade = r10;
        this.errorResId = r6;
        this.errorDrawable = r7;
        this.key = r8;
        if (r9 != null) goto L10;
        r9 = this;
    L10:
        this.tag = r9;
        return;
    L5:
        r11 = new RequestWeakReference(this, r2, r1.referenceQueue);
        goto L6
    }

    void cancel() {
        this.cancelled = true;
    }

    abstract void complete(Bitmap r1, Picasso.LoadedFrom r2);

    abstract void error(Exception r1);

    String getKey() {
        return this.key;
    }

    int getMemoryPolicy() {
        return this.memoryPolicy;
    }

    int getNetworkPolicy() {
        return this.networkPolicy;
    }

    Picasso getPicasso() {
        return this.picasso;
    }

    Picasso.Priority getPriority() {
        return this.request.priority;
    }

    Request getRequest() {
        return this.request;
    }

    Object getTag() {
        return this.tag;
    }

    T getTarget() {
        WeakReference<T> r0 = this.target;
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.get();
    }

    boolean isCancelled() {
        return this.cancelled;
    }

    boolean willReplay() {
        return this.willReplay;
    }
}
