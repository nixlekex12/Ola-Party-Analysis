package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import biz.CDynamic;
import biz.CInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetCInfoListRes extends AndroidMessage<GetCInfoListRes, Builder> {
    public static final ProtoAdapter<GetCInfoListRes> ADAPTER = null;
    public static final Parcelable.Creator<GetCInfoListRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.CInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<CInfo> cinfos;

    @WireField(adapter = "biz.CDynamic#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<CDynamic> dynamics;

    @WireField(adapter = "net.ihago.channel.srv.mgr.Background#ADAPTER", tag = 13)
    public final Background party_background;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 14)
    public final List<Integer> role_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 15)
    public final List<Integer> role_limit;

    public static final class Builder extends Message.Builder<GetCInfoListRes, Builder> {
        public List<CInfo> cinfos;
        public List<CDynamic> dynamics;
        public Background party_background;
        public Result result;
        public List<Integer> role_count;
        public List<Integer> role_limit;

        public Builder() {
            this.cinfos = Internal.newMutableList();
            this.dynamics = Internal.newMutableList();
            this.role_count = Internal.newMutableList();
            this.role_limit = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetCInfoListRes build() {
            return new GetCInfoListRes(this.result, this.cinfos, this.dynamics, this.party_background, this.role_count, this.role_limit, super.buildUnknownFields());
        }

        public Builder cinfos(List<CInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.cinfos = r1;
            return this;
        }

        public Builder dynamics(List<CDynamic> r1) {
            Internal.checkElementsNotNull(r1);
            this.dynamics = r1;
            return this;
        }

        public Builder party_background(Background r1) {
            this.party_background = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder role_count(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.role_count = r1;
            return this;
        }

        public Builder role_limit(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.role_limit = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetCInfoListRes> r0 = ProtoAdapter.newMessageAdapter(GetCInfoListRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetCInfoListRes(Result r9, List<CInfo> r10, List<CDynamic> r11, Background r12, List<Integer> r13, List<Integer> r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetCInfoListRes(Result r2, List<CInfo> r3, List<CDynamic> r4, Background r5, List<Integer> r6, List<Integer> r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.cinfos = Internal.immutableCopyOf("cinfos", r3);
        this.dynamics = Internal.immutableCopyOf("dynamics", r4);
        this.party_background = r5;
        this.role_count = Internal.immutableCopyOf("role_count", r6);
        this.role_limit = Internal.immutableCopyOf("role_limit", r7);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetCInfoListRes) == true) goto L8;
        return false;
    L8:
        GetCInfoListRes r6 = (GetCInfoListRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (this.cinfos.equals(r6.cinfos) == false) goto L23;
        if (this.dynamics.equals(r6.dynamics) == false) goto L23;
        if (Internal.equals(this.party_background, r6.party_background) == false) goto L23;
        if (this.role_count.equals(r6.role_count) == false) goto L23;
        if (this.role_limit.equals(r6.role_limit) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((((r1 + r4) * 37) + this.cinfos.hashCode()) * 37) + this.dynamics.hashCode()) * 37;
        Background r6 = this.party_background;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((((r5 + r3) * 37) + this.role_count.hashCode()) * 37) + this.role_limit.hashCode();
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.result = this.result;
        r0.cinfos = Internal.copyOf(this.cinfos);
        r0.dynamics = Internal.copyOf(this.dynamics);
        r0.party_background = this.party_background;
        r0.role_count = Internal.copyOf(this.role_count);
        r0.role_limit = Internal.copyOf(this.role_limit);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
