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
public final class ServerFindAllInnerGameReq extends AndroidMessage<ServerFindAllInnerGameReq, Builder> {
    public static final ProtoAdapter<ServerFindAllInnerGameReq> ADAPTER = null;
    public static final Parcelable.Creator<ServerFindAllInnerGameReq> CREATOR = null;
    public static final Integer DEFAULT_GROUPID = null;
    public static final Boolean DEFAULT_ISGETFORMATED = null;
    public static final Boolean DEFAULT_JUMPCACHE = null;
    public static final Integer DEFAULT_OSTYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 5)
    public final List<String> gids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer groupId;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean isGetFormated;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean jumpCache;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer osType;

    public static final class Builder extends Message.Builder<ServerFindAllInnerGameReq, Builder> {
        public List<String> gids;
        public int groupId;
        public boolean isGetFormated;
        public boolean jumpCache;
        public int osType;

        public Builder() {
            this.gids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ServerFindAllInnerGameReq build() {
            return new ServerFindAllInnerGameReq(Integer.valueOf(this.osType), Integer.valueOf(this.groupId), Boolean.valueOf(this.isGetFormated), Boolean.valueOf(this.jumpCache), this.gids, super.buildUnknownFields());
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

        public Builder isGetFormated(Boolean r1) {
            this.isGetFormated = r1.booleanValue();
            return this;
        }

        public Builder jumpCache(Boolean r1) {
            this.jumpCache = r1.booleanValue();
            return this;
        }

        public Builder osType(Integer r1) {
            this.osType = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ServerFindAllInnerGameReq> r0 = ProtoAdapter.newMessageAdapter(ServerFindAllInnerGameReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OSTYPE = 0;
        DEFAULT_GROUPID = 0;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_ISGETFORMATED = r1;
        DEFAULT_JUMPCACHE = r1;
    }

    public ServerFindAllInnerGameReq(Integer r8, Integer r9, Boolean r10, Boolean r11, List<String> r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public ServerFindAllInnerGameReq(Integer r2, Integer r3, Boolean r4, Boolean r5, List<String> r6, ByteString r7) {
        super(ADAPTER, r7);
        this.osType = r2;
        this.groupId = r3;
        this.isGetFormated = r4;
        this.jumpCache = r5;
        this.gids = Internal.immutableCopyOf("gids", r6);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ServerFindAllInnerGameReq) == true) goto L8;
        return false;
    L8:
        ServerFindAllInnerGameReq r6 = (ServerFindAllInnerGameReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.osType, r6.osType) == false) goto L21;
        if (Internal.equals(this.groupId, r6.groupId) == false) goto L21;
        if (Internal.equals(this.isGetFormated, r6.isGetFormated) == false) goto L21;
        if (Internal.equals(this.jumpCache, r6.jumpCache) == false) goto L21;
        if (this.gids.equals(r6.gids) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.osType;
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
        Boolean r9 = this.isGetFormated;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.jumpCache;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = ((r11 + r3) * 37) + this.gids.hashCode();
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
        r0.osType = this.osType.intValue();
        r0.groupId = this.groupId.intValue();
        r0.isGetFormated = this.isGetFormated.booleanValue();
        r0.jumpCache = this.jumpCache.booleanValue();
        r0.gids = Internal.copyOf(this.gids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
