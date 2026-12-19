package com.iab.omid.library.applovin.adsession;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iab.omid.library.applovin.internal.c;
import com.iab.omid.library.applovin.internal.e;
import com.iab.omid.library.applovin.internal.f;
import com.iab.omid.library.applovin.internal.i;
import com.iab.omid.library.applovin.publisher.AdSessionStatePublisher;
import com.iab.omid.library.applovin.publisher.b;
import com.iab.omid.library.applovin.utils.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class a extends AdSession {
    private final AdSessionContext a;
    private final AdSessionConfiguration b;
    private final f c;
    private com.iab.omid.library.applovin.weakreference.a d;
    private AdSessionStatePublisher e;
    private boolean f;
    private boolean g;
    private final String h;
    private boolean i;
    private boolean j;
    private PossibleObstructionListener k;

    a(AdSessionConfiguration r2, AdSessionContext r3) {
        this(r2, r3, UUID.randomUUID().toString());
    }

    a(AdSessionConfiguration r3, AdSessionContext r4, String r5) {
        this.c = new f();
        this.f = false;
        this.g = false;
        this.b = r3;
        this.a = r4;
        this.h = r5;
        b(null);
        if (r4.getAdSessionContextType() != AdSessionContextType.HTML) goto L5;
    L8:
        AdSessionStatePublisher r0 = new com.iab.omid.library.applovin.publisher.a(r5, r4.getWebView());
    L9:
        this.e = r0;
        this.e.i();
        c.c().a(this);
        this.e.a(r3);
        return;
    L5:
        if (r4.getAdSessionContextType() == AdSessionContextType.JAVASCRIPT) goto L8;
        r0 = new b(r5, r4.getInjectedResourcesMap(), r4.getOmidJsScriptContent());
        goto L9
    }

    private void a() {
        if (this.i == true) goto L6;
        return;
    L6:
        throw new IllegalStateException("Impression event can only be sent once");
    }

    private void a(View r4) {
        Collection<a> r0 = c.c().b();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isEmpty() == true) goto L22;
        Iterator<a> r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L23;
        a r2 = r1.next();
        if (r2 == this) goto L8;
        if (r2.c() != r4) goto L8;
        r2.d.clear();
        goto L8
    L23:
        return;
    }

    private void b() {
        if (this.j == true) goto L6;
        return;
    L6:
        throw new IllegalStateException("Loaded event can only be sent once");
    }

    private void b(View r2) {
        this.d = new com.iab.omid.library.applovin.weakreference.a(r2);
    }

    public void a(List<com.iab.omid.library.applovin.weakreference.a> r3) {
        if (e() == false) goto L17;
        ArrayList r0 = new ArrayList();
        Iterator<com.iab.omid.library.applovin.weakreference.a> r4 = r3.iterator();
    L6:
        if (r4.hasNext() == false) goto L10;
        View r1 = r4.next().get();
        if (r1 == null) goto L6;
        r0.add(r1);
        goto L6
    L10:
        this.k.onPossibleObstructionsDetected(this.h, r0);
        return;
    }

    void a(@NonNull JSONObject r2) {
        b();
        getAdSessionStatePublisher().a(r2);
        this.j = true;
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void addFriendlyObstruction(View r2, FriendlyObstructionPurpose r3, @Nullable String r4) {
        if (this.g == false) goto L5;
        return;
    L5:
        this.c.a(r2, r3, r4);
    }

    public View c() {
        return this.d.get();
    }

    public List<e> d() {
        return this.c.a();
    }

    public boolean e() {
        if (this.k == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void error(ErrorType r2, String r3) {
        if (this.g == true) goto L7;
        g.a(r2, "Error type is null");
        g.a(r3, "Message is null");
        getAdSessionStatePublisher().a(r2, r3);
        return;
    L7:
        throw new IllegalStateException("AdSession is finished");
    }

    public boolean f() {
        if (this.f == true) goto L5;
    L7:
        return false;
    L5:
        if (this.g == true) goto L7;
        return true;
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void finish() {
        if (this.g == false) goto L5;
        return;
    L5:
        this.d.clear();
        removeAllFriendlyObstructions();
        this.g = true;
        getAdSessionStatePublisher().f();
        c.c().b(this);
        getAdSessionStatePublisher().b();
        this.e = null;
        this.k = null;
    }

    public boolean g() {
        return this.g;
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public String getAdSessionId() {
        return this.h;
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public AdSessionStatePublisher getAdSessionStatePublisher() {
        return this.e;
    }

    public boolean h() {
        return this.b.isNativeImpressionOwner();
    }

    public boolean i() {
        return this.b.isNativeMediaEventsOwner();
    }

    public boolean j() {
        return this.f;
    }

    void k() {
        a();
        getAdSessionStatePublisher().g();
        this.i = true;
    }

    void l() {
        b();
        getAdSessionStatePublisher().h();
        this.j = true;
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void registerAdView(View r2) {
        if (this.g == false) goto L5;
        return;
    L5:
        g.a(r2, "AdView is null");
        if (c() != r2) goto L8;
        return;
    L8:
        b(r2);
        getAdSessionStatePublisher().a();
        a(r2);
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void removeAllFriendlyObstructions() {
        if (this.g == false) goto L5;
        return;
    L5:
        this.c.b();
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void removeFriendlyObstruction(View r2) {
        if (this.g == false) goto L5;
        return;
    L5:
        this.c.c(r2);
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void setPossibleObstructionListener(PossibleObstructionListener r1) {
        this.k = r1;
    }

    @Override // com.iab.omid.library.applovin.adsession.AdSession
    public void start() {
        if (this.f == false) goto L5;
        return;
    L5:
        this.f = true;
        c.c().c(this);
        float r0 = i.c().b();
        this.e.a(r0);
        this.e.a(com.iab.omid.library.applovin.internal.a.a().b());
        this.e.a(this, this.a);
    }
}
