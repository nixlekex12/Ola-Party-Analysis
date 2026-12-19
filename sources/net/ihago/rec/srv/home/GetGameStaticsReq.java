package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetGameStaticsReq extends AndroidMessage<GetGameStaticsReq, Builder> {
    public static final ProtoAdapter<GetGameStaticsReq> ADAPTER = null;
    public static final Parcelable.Creator<GetGameStaticsReq> CREATOR = null;
    public static final String DEFAULT_CAMPAIGN = "";
    public static final String DEFAULT_DEEPLINK = "";
    public static final ExpandPkgType DEFAULT_EXPANDPKG = null;
    public static final Integer DEFAULT_GAMEGROUP = null;
    public static final String DEFAULT_GAMELANG = "";
    public static final Long DEFAULT_GVER = null;
    public static final String DEFAULT_INSTALLCHANNEL = "";
    public static final Boolean DEFAULT_ISDUMP = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String Campaign;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String DeepLink;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", keyAdapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Map<Long, Long> GStaType;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", keyAdapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Map<Long, Long> GStaVers;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long GVer;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer GameGroup;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String GameLang;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String InstallChannel;
    private boolean __isDefaultInstance;
    private int _expandPkg_value;

    @WireField(adapter = "net.ihago.rec.srv.home.ExpandPkgType#ADAPTER", tag = 5)
    public final ExpandPkgType expandPkg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean isDump;

    public static final class Builder extends Message.Builder<GetGameStaticsReq, Builder> {
        public String Campaign;
        public String DeepLink;
        public Map<Long, Long> GStaType;
        public Map<Long, Long> GStaVers;
        public long GVer;
        public int GameGroup;
        public String GameLang;
        public String InstallChannel;
        private int _expandPkg_value;
        public ExpandPkgType expandPkg;
        public boolean isDump;

        public Builder() {
            this.GStaVers = Internal.newMutableMap();
            this.GStaType = Internal.newMutableMap();
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._expandPkg_value = r1;
            return r1;
        }

        public Builder Campaign(String r1) {
            this.Campaign = r1;
            return this;
        }

        public Builder DeepLink(String r1) {
            this.DeepLink = r1;
            return this;
        }

        public Builder GStaType(Map<Long, Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.GStaType = r1;
            return this;
        }

        public Builder GStaVers(Map<Long, Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.GStaVers = r1;
            return this;
        }

        public Builder GVer(Long r3) {
            this.GVer = r3.longValue();
            return this;
        }

        public Builder GameGroup(Integer r1) {
            this.GameGroup = r1.intValue();
            return this;
        }

        public Builder GameLang(String r1) {
            this.GameLang = r1;
            return this;
        }

        public Builder InstallChannel(String r1) {
            this.InstallChannel = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGameStaticsReq build() {
            return new GetGameStaticsReq(Long.valueOf(this.GVer), this.GStaVers, this.GameLang, Integer.valueOf(this.GameGroup), this.expandPkg, this._expandPkg_value, this.GStaType, this.DeepLink, this.Campaign, this.InstallChannel, Boolean.valueOf(this.isDump), super.buildUnknownFields());
        }

        public Builder expandPkg(ExpandPkgType r2) {
            this.expandPkg = r2;
            if (r2 == ExpandPkgType.UNRECOGNIZED) goto L5;
            this._expandPkg_value = r2.getValue();
        L5:
            return this;
        }

        public Builder isDump(Boolean r1) {
            this.isDump = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetGameStaticsReq> r0 = ProtoAdapter.newMessageAdapter(GetGameStaticsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GVER = 0L;
        DEFAULT_GAMEGROUP = 0;
        DEFAULT_EXPANDPKG = ExpandPkgType.ExpNone;
        DEFAULT_ISDUMP = Boolean.FALSE;
    }

    public GetGameStaticsReq(Long r14, Map<Long, Long> r15, String r16, Integer r17, ExpandPkgType r18, int r19, Map<Long, Long> r20, String r21, String r22, String r23, Boolean r24) {
        this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, ByteString.EMPTY);
    }

    public GetGameStaticsReq(Long r2, Map<Long, Long> r3, String r4, Integer r5, ExpandPkgType r6, int r7, Map<Long, Long> r8, String r9, String r10, String r11, Boolean r12, ByteString r13) {
        super(ADAPTER, r13);
        this._expandPkg_value = DEFAULT_EXPANDPKG.getValue();
        this.GVer = r2;
        this.GStaVers = Internal.immutableCopyOf("GStaVers", r3);
        this.GameLang = r4;
        this.GameGroup = r5;
        this.expandPkg = r6;
        this._expandPkg_value = r7;
        this.GStaType = Internal.immutableCopyOf("GStaType", r8);
        this.DeepLink = r9;
        this.Campaign = r10;
        this.InstallChannel = r11;
        this.isDump = r12;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGameStaticsReq) == true) goto L8;
        return false;
    L8:
        GetGameStaticsReq r6 = (GetGameStaticsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L33:
        return false;
    L11:
        if (Internal.equals(this.GVer, r6.GVer) == false) goto L33;
        if (this.GStaVers.equals(r6.GStaVers) == false) goto L33;
        if (Internal.equals(this.GameLang, r6.GameLang) == false) goto L33;
        if (Internal.equals(this.GameGroup, r6.GameGroup) == false) goto L33;
        if (Internal.equals(this.expandPkg, r6.expandPkg) == false) goto L33;
        if (Internal.equals(Integer.valueOf(this._expandPkg_value), Integer.valueOf(r6._expandPkg_value)) == false) goto L33;
        if (this.GStaType.equals(r6.GStaType) == false) goto L33;
        if (Internal.equals(this.DeepLink, r6.DeepLink) == false) goto L33;
        if (Internal.equals(this.Campaign, r6.Campaign) == false) goto L33;
        if (Internal.equals(this.InstallChannel, r6.InstallChannel) == false) goto L33;
        if (Internal.equals(this.isDump, r6.isDump) == false) goto L33;
        return true;
    }

    public final int getExpandPkgValue() {
        return this._expandPkg_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.GVer;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.GStaVers.hashCode()) * 37;
        String r6 = this.GameLang;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.GameGroup;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        ExpandPkgType r12 = this.expandPkg;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((((r11 + r13) * 37) + this._expandPkg_value) * 37) + this.GStaType.hashCode()) * 37;
        String r15 = this.DeepLink;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.Campaign;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.InstallChannel;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Boolean r24 = this.isDump;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
        this.hashCode = r25;
        return r25;
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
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
    L37:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.GVer = this.GVer.longValue();
        r0.GStaVers = Internal.copyOf(this.GStaVers);
        r0.GameLang = this.GameLang;
        r0.GameGroup = this.GameGroup.intValue();
        r0.expandPkg = this.expandPkg;
        Builder.access$002(r0, this._expandPkg_value);
        r0.GStaType = Internal.copyOf(this.GStaType);
        r0.DeepLink = this.DeepLink;
        r0.Campaign = this.Campaign;
        r0.InstallChannel = this.InstallChannel;
        r0.isDump = this.isDump.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
