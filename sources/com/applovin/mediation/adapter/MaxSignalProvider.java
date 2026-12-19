package com.applovin.mediation.adapter;

import android.app.Activity;
import com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener;
import com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters;

/* JADX INFO: loaded from: classes.dex */
public interface MaxSignalProvider {
    void collectSignal(MaxAdapterSignalCollectionParameters r1, Activity r2, MaxSignalCollectionListener r3);
}
