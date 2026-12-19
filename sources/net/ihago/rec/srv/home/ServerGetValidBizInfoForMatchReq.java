package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ServerGetValidBizInfoForMatchReq extends AndroidMessage<ServerGetValidBizInfoForMatchReq, Builder> {
    public static final ProtoAdapter<ServerGetValidBizInfoForMatchReq> ADAPTER = null;
    public static final Parcelable.Creator<ServerGetValidBizInfoForMatchReq> CREATOR = null;
    public static final Integer DEFAULT_GROUPID = null;
    public static final String DEFAULT_LANGCODE = "";
    public static final Integer DEFAULT_OSTYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 4)
    public final List<String> gids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer groupId;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String langCode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer osType;

    public static final class Builder extends Message.Builder<ServerGetValidBizInfoForMatchReq, Builder> {
        public List<String> gids;
        public int groupId;
        public String langCode;
        public int osType;

        public Builder() {
            this.gids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ServerGetValidBizInfoForMatchReq build() {
            return new ServerGetValidBizInfoForMatchReq(this.langCode, Integer.valueOf(this.groupId), Integer.valueOf(this.osType), this.gids, super.buildUnknownFields());
        }

        public Builder gids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.gids = r1;
            return this;
        }

        public Builder groupId(Integer r1) {
            this.groupId = r1.intValue();
            return this;
        }

        public Builder langCode(String r1) {
            this.langCode = r1;
            return this;
        }

        public Builder osType(Integer r1) {
            this.osType = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ServerGetValidBizInfoForMatchReq> r0 = ProtoAdapter.newMessageAdapter(ServerGetValidBizInfoForMatchReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GROUPID = 0;
        DEFAULT_OSTYPE = 0;
    }

    public ServerGetValidBizInfoForMatchReq(String r7, Integer r8, Integer r9, List<String> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public ServerGetValidBizInfoForMatchReq(String r2, Integer r3, Integer r4, List<String> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.langCode = r2;
        this.groupId = r3;
        this.osType = r4;
        this.gids = Internal.immutableCopyOf("gids", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ServerGetValidBizInfoForMatchReq) == true) goto L8;
        return false;
    L8:
        ServerGetValidBizInfoForMatchReq r6 = (ServerGetValidBizInfoForMatchReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.langCode, r6.langCode) == false) goto L19;
        if (Internal.equals(this.groupId, r6.groupId) == false) goto L19;
        if (Internal.equals(this.osType, r6.osType) == false) goto L19;
        if (this.gids.equals(r6.gids) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.langCode;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.groupId;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.osType;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this.gids.hashCode();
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
        r0.langCode = this.langCode;
        r0.groupId = this.groupId.intValue();
        r0.osType = this.osType.intValue();
        r0.gids = Internal.copyOf(this.gids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
