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
public final class ServerFindValidGameReq extends AndroidMessage<ServerFindValidGameReq, Builder> {
    public static final ProtoAdapter<ServerFindValidGameReq> ADAPTER = null;
    public static final Parcelable.Creator<ServerFindValidGameReq> CREATOR = null;
    public static final Integer DEFAULT_GROUID = null;
    public static final Boolean DEFAULT_ISGETFORMATED = null;
    public static final Boolean DEFAULT_JUMPCACHE = null;
    public static final String DEFAULT_LANGCODE = "";
    public static final Integer DEFAULT_OSTYPE = null;
    public static final String DEFAULT_REGION = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 6)
    public final List<String> gids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer grouId;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean isGetFormated;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean jumpCache;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String langCode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer osType;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String region;

    public static final class Builder extends Message.Builder<ServerFindValidGameReq, Builder> {
        public List<String> gids;
        public int grouId;
        public boolean isGetFormated;
        public boolean jumpCache;
        public String langCode;
        public int osType;
        public String region;

        public Builder() {
            this.gids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ServerFindValidGameReq build() {
            return new ServerFindValidGameReq(this.langCode, Integer.valueOf(this.osType), Integer.valueOf(this.grouId), Boolean.valueOf(this.isGetFormated), Boolean.valueOf(this.jumpCache), this.gids, this.region, super.buildUnknownFields());
        }

        public Builder gids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.gids = r1;
            return this;
        }

        public Builder grouId(Integer r1) {
            this.grouId = r1.intValue();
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

        public Builder langCode(String r1) {
            this.langCode = r1;
            return this;
        }

        public Builder osType(Integer r1) {
            this.osType = r1.intValue();
            return this;
        }

        public Builder region(String r1) {
            this.region = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ServerFindValidGameReq> r0 = ProtoAdapter.newMessageAdapter(ServerFindValidGameReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OSTYPE = 0;
        DEFAULT_GROUID = 0;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_ISGETFORMATED = r1;
        DEFAULT_JUMPCACHE = r1;
    }

    public ServerFindValidGameReq(String r10, Integer r11, Integer r12, Boolean r13, Boolean r14, List<String> r15, String r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public ServerFindValidGameReq(String r2, Integer r3, Integer r4, Boolean r5, Boolean r6, List<String> r7, String r8, ByteString r9) {
        super(ADAPTER, r9);
        this.langCode = r2;
        this.osType = r3;
        this.grouId = r4;
        this.isGetFormated = r5;
        this.jumpCache = r6;
        this.gids = Internal.immutableCopyOf("gids", r7);
        this.region = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ServerFindValidGameReq) == true) goto L8;
        return false;
    L8:
        ServerFindValidGameReq r6 = (ServerFindValidGameReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.langCode, r6.langCode) == false) goto L25;
        if (Internal.equals(this.osType, r6.osType) == false) goto L25;
        if (Internal.equals(this.grouId, r6.grouId) == false) goto L25;
        if (Internal.equals(this.isGetFormated, r6.isGetFormated) == false) goto L25;
        if (Internal.equals(this.jumpCache, r6.jumpCache) == false) goto L25;
        if (this.gids.equals(r6.gids) == false) goto L25;
        if (Internal.equals(this.region, r6.region) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.langCode;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.osType;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.grouId;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.isGetFormated;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.jumpCache;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((r14 + r16) * 37) + this.gids.hashCode()) * 37;
        String r18 = this.region;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
    L23:
        r16 = 0;
        goto L24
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
    L29:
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
        r0.osType = this.osType.intValue();
        r0.grouId = this.grouId.intValue();
        r0.isGetFormated = this.isGetFormated.booleanValue();
        r0.jumpCache = this.jumpCache.booleanValue();
        r0.gids = Internal.copyOf(this.gids);
        r0.region = this.region;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
