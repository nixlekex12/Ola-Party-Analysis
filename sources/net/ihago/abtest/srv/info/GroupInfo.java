package net.ihago.abtest.srv.info;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GroupInfo extends AndroidMessage<GroupInfo, Builder> {
    public static final ProtoAdapter<GroupInfo> ADAPTER = null;
    public static final Parcelable.Creator<GroupInfo> CREATOR = null;
    public static final String DEFAULT_GROUPID = "";
    public static final String DEFAULT_LAYERID = "";
    public static final String DEFAULT_TESTID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String groupid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String layerid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String testid;

    public static final class Builder extends Message.Builder<GroupInfo, Builder> {
        public String groupid;
        public String layerid;
        public String testid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GroupInfo build() {
            return new GroupInfo(this.layerid, this.testid, this.groupid, super.buildUnknownFields());
        }

        public Builder groupid(String r1) {
            this.groupid = r1;
            return this;
        }

        public Builder layerid(String r1) {
            this.layerid = r1;
            return this;
        }

        public Builder testid(String r1) {
            this.testid = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GroupInfo> r0 = ProtoAdapter.newMessageAdapter(GroupInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GroupInfo(String r2, String r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GroupInfo(String r2, String r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.layerid = r2;
        this.testid = r3;
        this.groupid = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GroupInfo) == true) goto L8;
        return false;
    L8:
        GroupInfo r6 = (GroupInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.layerid, r6.layerid) == false) goto L17;
        if (Internal.equals(this.testid, r6.testid) == false) goto L17;
        if (Internal.equals(this.groupid, r6.groupid) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.layerid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.testid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.groupid;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.layerid = this.layerid;
        r0.testid = this.testid;
        r0.groupid = this.groupid;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
