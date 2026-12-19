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
public final class ServerGetGameInfoByGidsReq extends AndroidMessage<ServerGetGameInfoByGidsReq, Builder> {
    public static final ProtoAdapter<ServerGetGameInfoByGidsReq> ADAPTER = null;
    public static final Parcelable.Creator<ServerGetGameInfoByGidsReq> CREATOR = null;
    public static final Integer DEFAULT_GROUPID = null;
    public static final String DEFAULT_LANG = "";
    public static final Integer DEFAULT_PLATFORM = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> gameId;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer groupId;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String lang;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer platform;

    @WireField(adapter = "net.ihago.rec.srv.home.ServerInnerGinfo#ADAPTER", tag = 3)
    public final ServerInnerGinfo selector;

    public static final class Builder extends Message.Builder<ServerGetGameInfoByGidsReq, Builder> {
        public List<String> gameId;
        public int groupId;
        public String lang;
        public int platform;
        public ServerInnerGinfo selector;

        public Builder() {
            this.gameId = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ServerGetGameInfoByGidsReq build() {
            return new ServerGetGameInfoByGidsReq(this.gameId, this.lang, this.selector, Integer.valueOf(this.groupId), Integer.valueOf(this.platform), super.buildUnknownFields());
        }

        public Builder gameId(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.gameId = r1;
            return this;
        }

        public Builder groupId(Integer r1) {
            this.groupId = r1.intValue();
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

        public Builder selector(ServerInnerGinfo r1) {
            this.selector = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ServerGetGameInfoByGidsReq> r0 = ProtoAdapter.newMessageAdapter(ServerGetGameInfoByGidsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GROUPID = 0;
        DEFAULT_PLATFORM = 0;
    }

    public ServerGetGameInfoByGidsReq(List<String> r8, String r9, ServerInnerGinfo r10, Integer r11, Integer r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public ServerGetGameInfoByGidsReq(List<String> r2, String r3, ServerInnerGinfo r4, Integer r5, Integer r6, ByteString r7) {
        super(ADAPTER, r7);
        this.gameId = Internal.immutableCopyOf("gameId", r2);
        this.lang = r3;
        this.selector = r4;
        this.groupId = r5;
        this.platform = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ServerGetGameInfoByGidsReq) == true) goto L8;
        return false;
    L8:
        ServerGetGameInfoByGidsReq r6 = (ServerGetGameInfoByGidsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (this.gameId.equals(r6.gameId) == false) goto L21;
        if (Internal.equals(this.lang, r6.lang) == false) goto L21;
        if (Internal.equals(this.selector, r6.selector) == false) goto L21;
        if (Internal.equals(this.groupId, r6.groupId) == false) goto L21;
        if (Internal.equals(this.platform, r6.platform) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = ((unknownFields().hashCode() * 37) + this.gameId.hashCode()) * 37;
        String r2 = this.lang;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        ServerInnerGinfo r6 = this.selector;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.groupId;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.platform;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.gameId = Internal.copyOf(this.gameId);
        r0.lang = this.lang;
        r0.selector = this.selector;
        r0.groupId = this.groupId.intValue();
        r0.platform = this.platform.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
