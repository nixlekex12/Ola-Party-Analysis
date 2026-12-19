package com.google.firebase.components;

import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public interface ComponentContainer {
    <T> T get(Qualified<T> r1);

    <T> T get(Class<T> r1);

    <T> Deferred<T> getDeferred(Qualified<T> r1);

    <T> Deferred<T> getDeferred(Class<T> r1);

    <T> Provider<T> getProvider(Qualified<T> r1);

    <T> Provider<T> getProvider(Class<T> r1);

    <T> Set<T> setOf(Qualified<T> r1);

    <T> Set<T> setOf(Class<T> r1);

    <T> Provider<Set<T>> setOfProvider(Qualified<T> r1);

    <T> Provider<Set<T>> setOfProvider(Class<T> r1);
}
