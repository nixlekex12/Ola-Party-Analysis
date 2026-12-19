package net.ihago.uinfo.api.uinfo;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetUinfoByVerReq extends AndroidMessage<GetUinfoByVerReq, Builder> {
    public static final ProtoAdapter<GetUinfoByVerReq> ADAPTER = null;
    public static final Parcelable.Creator<GetUinfoByVerReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 3)
    public final List<String> extra_fields;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public final List<String> fields;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 4)
    public final UserInfo selector;

    @WireField(adapter = "net.ihago.uinfo.api.uinfo.UIDVer#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<UIDVer> uids;

    public static final class Builder extends Message.Builder<GetUinfoByVerReq, Builder> {
        public List<String> extra_fields;
        public List<String> fields;
        public UserInfo selector;
        public List<UIDVer> uids;

        public Builder() {
            this.uids = Internal.newMutableList();
            this.fields = Internal.newMutableList();
            this.extra_fields = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUinfoByVerReq build() {
            return new GetUinfoByVerReq(this.uids, this.fields, this.extra_fields, this.selector, super.buildUnknownFields());
        }

        public Builder extra_fields(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.extra_fields = r1;
            return this;
        }

        public Builder fields(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.fields = r1;
            return this;
        }

        public Builder selector(UserInfo r1) {
            this.selector = r1;
            return this;
        }

        public Builder uids(List<UIDVer> r1) {
            Internal.checkElementsNotNull(r1);
            this.uids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetUinfoByVerReq> r0 = ProtoAdapter.newMessageAdapter(GetUinfoByVerReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetUinfoByVerReq(List<UIDVer> r7, List<String> r8, List<String> r9, UserInfo r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetUinfoByVerReq(List<UIDVer> r2, List<String> r3, List<String> r4, UserInfo r5, ByteString r6) {
        super(ADAPTER, r6);
        this.uids = Internal.immutableCopyOf("uids", r2);
        this.fields = Internal.immutableCopyOf("fields", r3);
        this.extra_fields = Internal.immutableCopyOf("extra_fields", r4);
        this.selector = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUinfoByVerReq) == true) goto L8;
        return false;
    L8:
        GetUinfoByVerReq r6 = (GetUinfoByVerReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (this.uids.equals(r6.uids) == false) goto L19;
        if (this.fields.equals(r6.fields) == false) goto L19;
        if (this.extra_fields.equals(r6.extra_fields) == false) goto L19;
        if (Internal.equals(this.selector, r6.selector) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = ((((((unknownFields().hashCode() * 37) + this.uids.hashCode()) * 37) + this.fields.hashCode()) * 37) + this.extra_fields.hashCode()) * 37;
        UserInfo r2 = this.selector;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.uids = Internal.copyOf(this.uids);
        r0.fields = Internal.copyOf(this.fields);
        r0.extra_fields = Internal.copyOf(this.extra_fields);
        r0.selector = this.selector;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
