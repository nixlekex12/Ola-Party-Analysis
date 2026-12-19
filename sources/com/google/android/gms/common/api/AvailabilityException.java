package com.google.android.gms.common.api;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.collection.a;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.internal.ApiKey;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class AvailabilityException extends Exception {
    private final a zaa;

    public AvailabilityException(@NonNull a r1) {
        this.zaa = r1;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @NonNull
    public ConnectionResult getConnectionResult(@NonNull GoogleApi<? extends Api.ApiOptions> r5) {
        ApiKey<O> r6 = r5.getApiKey();
        Object r0 = this.zaa.get(r6);
        String r1 = "The given API (" + r6.zaa() + ") was not part of the availability request.";
        if (r0 == null) goto L5;
        boolean r2 = true;
    L6:
        Preconditions.checkArgument(r2, r1);
        return (ConnectionResult) Preconditions.checkNotNull((ConnectionResult) this.zaa.get(r6));
    L5:
        r2 = false;
        goto L6
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @NonNull
    public ConnectionResult getConnectionResult(@NonNull HasApiKey<? extends Api.ApiOptions> r5) {
        ApiKey<O> r6 = r5.getApiKey();
        Object r0 = this.zaa.get(r6);
        String r1 = "The given API (" + r6.zaa() + ") was not part of the availability request.";
        if (r0 == null) goto L5;
        boolean r2 = true;
    L6:
        Preconditions.checkArgument(r2, r1);
        return (ConnectionResult) Preconditions.checkNotNull((ConnectionResult) this.zaa.get(r6));
    L5:
        r2 = false;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Throwable
    @NonNull
    public String getMessage() {
        ArrayList r0 = new ArrayList();
        Iterator r1 = this.zaa.keySet().iterator();
        boolean r3 = true;
    L4:
        if (r1.hasNext() == false) goto L6;
        ApiKey r4 = (ApiKey) r1.next();
        ConnectionResult r5 = (ConnectionResult) Preconditions.checkNotNull((ConnectionResult) this.zaa.get(r4));
        r3 = r3 & (!r5.isSuccess());
        r0.add(r4.zaa() + ": " + String.valueOf(r5));
        goto L4
    L6:
        StringBuilder r2 = new StringBuilder();
        if (r3 == false) goto L9;
        String r6 = "None of the queried APIs are available. ";
    L10:
        r2.append(r6);
        r2.append(TextUtils.join("; ", r0));
        return r2.toString();
    L9:
        r6 = "Some of the queried APIs are unavailable. ";
        goto L10
    }
}
