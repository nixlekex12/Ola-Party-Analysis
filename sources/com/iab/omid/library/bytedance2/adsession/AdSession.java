package com.iab.omid.library.bytedance2.adsession;

import android.view.View;
import androidx.annotation.Nullable;
import com.iab.omid.library.bytedance2.publisher.AdSessionStatePublisher;
import com.iab.omid.library.bytedance2.utils.g;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AdSession {
    public AdSession() {
    }

    public static AdSession createAdSession(AdSessionConfiguration r1, AdSessionContext r2) {
        g.a();
        g.a(r1, "AdSessionConfiguration is null");
        g.a(r2, "AdSessionContext is null");
        return new a(r1, r2);
    }

    public abstract void addFriendlyObstruction(View r1, FriendlyObstructionPurpose r2, @Nullable String r3);

    public abstract void error(ErrorType r1, String r2);

    public abstract void finish();

    public abstract String getAdSessionId();

    public abstract AdSessionStatePublisher getAdSessionStatePublisher();

    public abstract void registerAdView(View r1);

    public abstract void removeAllFriendlyObstructions();

    public abstract void removeFriendlyObstruction(View r1);

    public abstract void setPossibleObstructionListener(PossibleObstructionListener r1);

    public abstract void start();
}
