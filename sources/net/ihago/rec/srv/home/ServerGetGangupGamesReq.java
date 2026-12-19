package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ServerGetGangupGamesReq extends AndroidMessage<ServerGetGangupGamesReq, Builder> {
    public static final ProtoAdapter<ServerGetGangupGamesReq> ADAPTER = null;
    public static final Parcelable.Creator<ServerGetGangupGamesReq> CREATOR = null;
    public static final Integer DEFAULT_GROUPID = null;
    public static final String DEFAULT_LANG = "";
    public static final Integer DEFAULT_PLATFORM = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer groupID;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String lang;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer platform;

    public static final class Builder extends Message.Builder<ServerGetGangupGamesReq, Builder> {
        public int groupID;
        public String lang;
        public int platform;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ServerGetGangupGamesReq build() {
            return new ServerGetGangupGamesReq(Integer.valueOf(this.groupID), this.lang, Integer.valueOf(this.platform), super.buildUnknownFields());
        }

        public Builder groupID(Integer r1) {
            this.groupID = r1.intValue();
            return this;
        }

        public Builder lang(String r1) {
            this.lang = r1;
            return this;
        }

        public Builder platform(Integer r1) {
            this.platform = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ServerGetGangupGamesReq> r0 = ProtoAdapter.newMessageAdapter(ServerGetGangupGamesReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GROUPID = 0;
        DEFAULT_PLATFORM = 0;
    }

    public ServerGetGangupGamesReq(Integer r2, String r3, Integer r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public ServerGetGangupGamesReq(Integer r2, String r3, Integer r4, ByteString r5) {
        super(ADAPTER, r5);
        this.groupID = r2;
        this.lang = r3;
        this.platform = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ServerGetGangupGamesReq) == true) goto L8;
        return false;
    L8:
        ServerGetGangupGamesReq r6 = (ServerGetGangupGamesReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.groupID, r6.groupID) == false) goto L17;
        if (Internal.equals(this.lang, r6.lang) == false) goto L17;
        if (Internal.equals(this.platform, r6.platform) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.groupID;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.lang;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.platform;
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
        r0.groupID = this.groupID.intValue();
        r0.lang = this.lang;
        r0.platform = this.platform.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
