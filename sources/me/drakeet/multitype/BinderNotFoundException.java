package me.drakeet.multitype;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes10.dex */
class BinderNotFoundException extends RuntimeException {
    BinderNotFoundException(@NonNull Class<?> r3) {
        super("Do you have registered {className}.class to the binder in the adapter/pool?".replace("{className}", r3.getSimpleName()));
    }
}
