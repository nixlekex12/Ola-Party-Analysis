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
public final class GetHomePageReq extends AndroidMessage<GetHomePageReq, Builder> {
    public static final ProtoAdapter<GetHomePageReq> ADAPTER = null;
    public static final Parcelable.Creator<GetHomePageReq> CREATOR = null;
    public static final Integer DEFAULT_AGE = null;
    public static final String DEFAULT_CAMPAIGN = "";
    public static final String DEFAULT_CHANNEL = "";
    public static final String DEFAULT_DEEPLINK = "";
    public static final ExpandPkgType DEFAULT_EXPANDPKG = null;
    public static final Long DEFAULT_FIRUSETIME = null;
    public static final Integer DEFAULT_GAMEGROUP = null;
    public static final String DEFAULT_GAMELANG = "";
    public static final Long DEFAULT_GVER = null;
    public static final String DEFAULT_INSTALLCHANNEL = "";
    public static final Boolean DEFAULT_ISCHAN = null;
    public static final Integer DEFAULT_REQUEST = null;
    public static final Integer DEFAULT_SEX = null;
    public static final Integer DEFAULT_START = null;
    public static final Integer DEFAULT_WEEKINCHANDAYS = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer Age;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 58)
    public final String Campaign;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 53)
    public final String Channel;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String DeepLink;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 55)
    public final Long FirUseTime;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", keyAdapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 56)
    public final Map<Long, Long> GStaType;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", keyAdapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Map<Long, Long> GStaVers;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long GVer;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 52)
    public final Integer GameGroup;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 51)
    public final String GameLang;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 59)
    public final String InstallChannel;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 50)
    public final Boolean IsChan;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer Request;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer Sex;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer Start;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", keyAdapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Map<Long, Long> TCDelta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", keyAdapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Map<Long, Long> TCTotal;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 57)
    public final Integer WeekInChanDays;
    private boolean __isDefaultInstance;
    private int _expandPkg_value;

    @WireField(adapter = "net.ihago.rec.srv.home.ExpandPkgType#ADAPTER", tag = 54)
    public final ExpandPkgType expandPkg;

    public static final class Builder extends Message.Builder<GetHomePageReq, Builder> {
        public int Age;
        public String Campaign;
        public String Channel;
        public String DeepLink;
        public long FirUseTime;
        public Map<Long, Long> GStaType;
        public Map<Long, Long> GStaVers;
        public long GVer;
        public int GameGroup;
        public String GameLang;
        public String InstallChannel;
        public boolean IsChan;
        public int Request;
        public int Sex;
        public int Start;
        public Map<Long, Long> TCDelta;
        public Map<Long, Long> TCTotal;
        public int WeekInChanDays;
        private int _expandPkg_value;
        public ExpandPkgType expandPkg;

        public Builder() {
            this.GStaVers = Internal.newMutableMap();
            this.TCTotal = Internal.newMutableMap();
            this.TCDelta = Internal.newMutableMap();
            this.GStaType = Internal.newMutableMap();
        }

        static /* synthetic */ int access$000(Builder r0) {
            return r0._expandPkg_value;
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._expandPkg_value = r1;
            return r1;
        }

        public Builder Age(Integer r1) {
            this.Age = r1.intValue();
            return this;
        }

        public Builder Campaign(String r1) {
            this.Campaign = r1;
            return this;
        }

        public Builder Channel(String r1) {
            this.Channel = r1;
            return this;
        }

        public Builder DeepLink(String r1) {
            this.DeepLink = r1;
            return this;
        }

        public Builder FirUseTime(Long r3) {
            this.FirUseTime = r3.longValue();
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

        public Builder IsChan(Boolean r1) {
            this.IsChan = r1.booleanValue();
            return this;
        }

        public Builder Request(Integer r1) {
            this.Request = r1.intValue();
            return this;
        }

        public Builder Sex(Integer r1) {
            this.Sex = r1.intValue();
            return this;
        }

        public Builder Start(Integer r1) {
            this.Start = r1.intValue();
            return this;
        }

        public Builder TCDelta(Map<Long, Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.TCDelta = r1;
            return this;
        }

        public Builder TCTotal(Map<Long, Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.TCTotal = r1;
            return this;
        }

        public Builder WeekInChanDays(Integer r1) {
            this.WeekInChanDays = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetHomePageReq build() {
            return new GetHomePageReq(this, super.buildUnknownFields());
        }

        public Builder expandPkg(ExpandPkgType r2) {
            this.expandPkg = r2;
            if (r2 == ExpandPkgType.UNRECOGNIZED) goto L5;
            this._expandPkg_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<GetHomePageReq> r0 = ProtoAdapter.newMessageAdapter(GetHomePageReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_START = 0;
        DEFAULT_REQUEST = 0;
        DEFAULT_GVER = 0L;
        DEFAULT_SEX = 0;
        DEFAULT_AGE = 0;
        DEFAULT_ISCHAN = Boolean.FALSE;
        DEFAULT_GAMEGROUP = 0;
        DEFAULT_EXPANDPKG = ExpandPkgType.ExpNone;
        DEFAULT_FIRUSETIME = 0L;
        DEFAULT_WEEKINCHANDAYS = 0;
    }

    public GetHomePageReq(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this._expandPkg_value = DEFAULT_EXPANDPKG.getValue();
        this.Start = Integer.valueOf(r3.Start);
        this.Request = Integer.valueOf(r3.Request);
        this.GVer = Long.valueOf(r3.GVer);
        this.GStaVers = Internal.immutableCopyOf("GStaVers", r3.GStaVers);
        this.TCTotal = Internal.immutableCopyOf("TCTotal", r3.TCTotal);
        this.TCDelta = Internal.immutableCopyOf("TCDelta", r3.TCDelta);
        this.DeepLink = r3.DeepLink;
        this.Sex = Integer.valueOf(r3.Sex);
        this.Age = Integer.valueOf(r3.Age);
        this.IsChan = Boolean.valueOf(r3.IsChan);
        this.GameLang = r3.GameLang;
        this.GameGroup = Integer.valueOf(r3.GameGroup);
        this.Channel = r3.Channel;
        this.expandPkg = r3.expandPkg;
        this._expandPkg_value = Builder.access$000(r3);
        this.FirUseTime = Long.valueOf(r3.FirUseTime);
        this.GStaType = Internal.immutableCopyOf("GStaType", r3.GStaType);
        this.WeekInChanDays = Integer.valueOf(r3.WeekInChanDays);
        this.Campaign = r3.Campaign;
        this.InstallChannel = r3.InstallChannel;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetHomePageReq) == true) goto L8;
        return false;
    L8:
        GetHomePageReq r6 = (GetHomePageReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L51:
        return false;
    L11:
        if (Internal.equals(this.Start, r6.Start) == false) goto L51;
        if (Internal.equals(this.Request, r6.Request) == false) goto L51;
        if (Internal.equals(this.GVer, r6.GVer) == false) goto L51;
        if (this.GStaVers.equals(r6.GStaVers) == false) goto L51;
        if (this.TCTotal.equals(r6.TCTotal) == false) goto L51;
        if (this.TCDelta.equals(r6.TCDelta) == false) goto L51;
        if (Internal.equals(this.DeepLink, r6.DeepLink) == false) goto L51;
        if (Internal.equals(this.Sex, r6.Sex) == false) goto L51;
        if (Internal.equals(this.Age, r6.Age) == false) goto L51;
        if (Internal.equals(this.IsChan, r6.IsChan) == false) goto L51;
        if (Internal.equals(this.GameLang, r6.GameLang) == false) goto L51;
        if (Internal.equals(this.GameGroup, r6.GameGroup) == false) goto L51;
        if (Internal.equals(this.Channel, r6.Channel) == false) goto L51;
        if (Internal.equals(this.expandPkg, r6.expandPkg) == false) goto L51;
        if (Internal.equals(Integer.valueOf(this._expandPkg_value), Integer.valueOf(r6._expandPkg_value)) == false) goto L51;
        if (Internal.equals(this.FirUseTime, r6.FirUseTime) == false) goto L51;
        if (this.GStaType.equals(r6.GStaType) == false) goto L51;
        if (Internal.equals(this.WeekInChanDays, r6.WeekInChanDays) == false) goto L51;
        if (Internal.equals(this.Campaign, r6.Campaign) == false) goto L51;
        if (Internal.equals(this.InstallChannel, r6.InstallChannel) == false) goto L51;
        return true;
    }

    public final int getExpandPkgValue() {
        return this._expandPkg_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L65;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.Start;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.Request;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.GVer;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((((((r8 + r10) * 37) + this.GStaVers.hashCode()) * 37) + this.TCTotal.hashCode()) * 37) + this.TCDelta.hashCode()) * 37;
        String r12 = this.DeepLink;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.Sex;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.Age;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Boolean r21 = this.IsChan;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.GameLang;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Integer r27 = this.GameGroup;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.Channel;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        ExpandPkgType r33 = this.expandPkg;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (((r32 + r34) * 37) + this._expandPkg_value) * 37;
        Long r36 = this.FirUseTime;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (((r35 + r37) * 37) + this.GStaType.hashCode()) * 37;
        Integer r39 = this.WeekInChanDays;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        String r42 = this.Campaign;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        String r45 = this.InstallChannel;
        if (r45 == null) goto L63;
        r3 = r45.hashCode();
    L63:
        int r46 = r44 + r3;
        this.hashCode = r46;
        return r46;
    L59:
        r43 = 0;
        goto L60
    L55:
        r40 = 0;
        goto L56
    L51:
        r37 = 0;
        goto L52
    L47:
        r34 = 0;
        goto L48
    L43:
        r31 = 0;
        goto L44
    L39:
        r28 = 0;
        goto L40
    L35:
        r25 = 0;
        goto L36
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
    L65:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.Start = this.Start.intValue();
        r0.Request = this.Request.intValue();
        r0.GVer = this.GVer.longValue();
        r0.GStaVers = Internal.copyOf(this.GStaVers);
        r0.TCTotal = Internal.copyOf(this.TCTotal);
        r0.TCDelta = Internal.copyOf(this.TCDelta);
        r0.DeepLink = this.DeepLink;
        r0.Sex = this.Sex.intValue();
        r0.Age = this.Age.intValue();
        r0.IsChan = this.IsChan.booleanValue();
        r0.GameLang = this.GameLang;
        r0.GameGroup = this.GameGroup.intValue();
        r0.Channel = this.Channel;
        r0.expandPkg = this.expandPkg;
        Builder.access$002(r0, this._expandPkg_value);
        r0.FirUseTime = this.FirUseTime.longValue();
        r0.GStaType = Internal.copyOf(this.GStaType);
        r0.WeekInChanDays = this.WeekInChanDays.intValue();
        r0.Campaign = this.Campaign;
        r0.InstallChannel = this.InstallChannel;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
