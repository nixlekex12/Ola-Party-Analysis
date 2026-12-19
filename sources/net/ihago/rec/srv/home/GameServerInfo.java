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
public final class GameServerInfo extends AndroidMessage<GameServerInfo, Builder> {
    public static final ProtoAdapter<GameServerInfo> ADAPTER = null;
    public static final Parcelable.Creator<GameServerInfo> CREATOR = null;
    public static final String DEFAULT_GID = "";
    public static final Boolean DEFAULT_GRAYENABLE = null;
    public static final String DEFAULT_GROUTER = "";
    public static final String DEFAULT_ID = "";
    public static final Integer DEFAULT_REGION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String gRouter;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean grayEnable;

    @WireField(adapter = "net.ihago.rec.srv.home.WebSocketItem#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<WebSocketItem> grayWebsockets;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer region;

    @WireField(adapter = "net.ihago.rec.srv.home.WebSocketItem#ADAPTER", label = WireField.Label.REPEATED, tag = 5)
    public final List<WebSocketItem> webSockets;

    public static final class Builder extends Message.Builder<GameServerInfo, Builder> {
        public String gRouter;
        public String gid;
        public boolean grayEnable;
        public List<WebSocketItem> grayWebsockets;
        public String id;
        public int region;
        public List<WebSocketItem> webSockets;

        public Builder() {
            this.grayWebsockets = Internal.newMutableList();
            this.webSockets = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameServerInfo build() {
            return new GameServerInfo(this.id, this.gid, Boolean.valueOf(this.grayEnable), this.grayWebsockets, this.webSockets, Integer.valueOf(this.region), this.gRouter, super.buildUnknownFields());
        }

        public Builder gRouter(String r1) {
            this.gRouter = r1;
            return this;
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }

        public Builder grayEnable(Boolean r1) {
            this.grayEnable = r1.booleanValue();
            return this;
        }

        public Builder grayWebsockets(List<WebSocketItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.grayWebsockets = r1;
            return this;
        }

        public Builder id(String r1) {
            this.id = r1;
            return this;
        }

        public Builder region(Integer r1) {
            this.region = r1.intValue();
            return this;
        }

        public Builder webSockets(List<WebSocketItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.webSockets = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GameServerInfo> r0 = ProtoAdapter.newMessageAdapter(GameServerInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GRAYENABLE = Boolean.FALSE;
        DEFAULT_REGION = 0;
    }

    public GameServerInfo(String r10, String r11, Boolean r12, List<WebSocketItem> r13, List<WebSocketItem> r14, Integer r15, String r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public GameServerInfo(String r2, String r3, Boolean r4, List<WebSocketItem> r5, List<WebSocketItem> r6, Integer r7, String r8, ByteString r9) {
        super(ADAPTER, r9);
        this.id = r2;
        this.gid = r3;
        this.grayEnable = r4;
        this.grayWebsockets = Internal.immutableCopyOf("grayWebsockets", r5);
        this.webSockets = Internal.immutableCopyOf("webSockets", r6);
        this.region = r7;
        this.gRouter = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameServerInfo) == true) goto L8;
        return false;
    L8:
        GameServerInfo r6 = (GameServerInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L25;
        if (Internal.equals(this.gid, r6.gid) == false) goto L25;
        if (Internal.equals(this.grayEnable, r6.grayEnable) == false) goto L25;
        if (this.grayWebsockets.equals(r6.grayWebsockets) == false) goto L25;
        if (this.webSockets.equals(r6.webSockets) == false) goto L25;
        if (Internal.equals(this.region, r6.region) == false) goto L25;
        if (Internal.equals(this.gRouter, r6.gRouter) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.gid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.grayEnable;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((((r8 + r10) * 37) + this.grayWebsockets.hashCode()) * 37) + this.webSockets.hashCode()) * 37;
        Integer r12 = this.region;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.gRouter;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.id = this.id;
        r0.gid = this.gid;
        r0.grayEnable = this.grayEnable.booleanValue();
        r0.grayWebsockets = Internal.copyOf(this.grayWebsockets);
        r0.webSockets = Internal.copyOf(this.webSockets);
        r0.region = this.region.intValue();
        r0.gRouter = this.gRouter;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
