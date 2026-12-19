package com.squareup.picasso;

/* JADX INFO: loaded from: classes4.dex */
public interface Callback {

    public static class EmptyCallback implements Callback {
        public EmptyCallback() {
        }

        @Override // com.squareup.picasso.Callback
        public void onError(Exception r1) {
        }

        @Override // com.squareup.picasso.Callback
        public void onSuccess() {
        }
    }

    void onError(Exception r1);

    void onSuccess();
}
