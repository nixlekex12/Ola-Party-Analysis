package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class MakeFriendsBCTab extends AndroidMessage<MakeFriendsBCTab, Builder> {
    public static final ProtoAdapter<MakeFriendsBCTab> ADAPTER = null;
    public static final Parcelable.Creator<MakeFriendsBCTab> CREATOR = null;
    public static final Long DEFAULT_MISC = null;
    public static final Long DEFAULT_TOTAL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long misc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long total;

    @WireField(adapter = "biz.UserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<UserInfo> users;

    public static final class Builder extends Message.Builder<MakeFriendsBCTab, Builder> {
        public long misc;
        public long total;
        public List<UserInfo> users;

        public Builder() {
            this.users = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MakeFriendsBCTab build() {
            return new MakeFriendsBCTab(Long.valueOf(this.total), this.users, Long.valueOf(this.misc), super.buildUnknownFields());
        }

        public Builder misc(Long r3) {
            this.misc = r3.longValue();
            return this;
        }

        public Builder total(Long r3) {
            this.total = r3.longValue();
            return this;
        }

        public Builder users(List<UserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.users = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<MakeFriendsBCTab> r0 = ProtoAdapter.newMessageAdapter(MakeFriendsBCTab.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TOTAL = 0L;
        DEFAULT_MISC = 0L;
    }

    public MakeFriendsBCTab(Long r2, List<UserInfo> r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public MakeFriendsBCTab(Long r2, List<UserInfo> r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.total = r2;
        this.users = Internal.immutableCopyOf("users", r3);
        this.misc = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MakeFriendsBCTab) == true) goto L8;
        return false;
    L8:
        MakeFriendsBCTab r6 = (MakeFriendsBCTab) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.total, r6.total) == false) goto L17;
        if (this.users.equals(r6.users) == false) goto L17;
        if (Internal.equals(this.misc, r6.misc) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.total;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.users.hashCode()) * 37;
        Long r6 = this.misc;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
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
        r0.total = this.total.longValue();
        r0.users = Internal.copyOf(this.users);
        r0.misc = this.misc.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
