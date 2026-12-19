package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetGameStatics4LudoisleRes extends AndroidMessage<GetGameStatics4LudoisleRes, Builder> {
    public static final ProtoAdapter<GetGameStatics4LudoisleRes> ADAPTER = null;
    public static final Parcelable.Creator<GetGameStatics4LudoisleRes> CREATOR = null;
    public static final Integer DEFAULT_GAMEGROUP = null;
    public static final String DEFAULT_GAMELANG = "";
    public static final Long DEFAULT_GVER = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "net.ihago.rec.srv.home.GameItemStatic#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<GameItemStatic> GStatics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long GVer;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public final Integer GameGroup;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String GameLang;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetGameStatics4LudoisleRes, Builder> {
        public List<GameItemStatic> GStatics;
        public long GVer;
        public int GameGroup;
        public String GameLang;
        public Result result;

        public Builder() {
            this.GStatics = Internal.newMutableList();
        }

        public Builder GStatics(List<GameItemStatic> r1) {
            Internal.checkElementsNotNull(r1);
            this.GStatics = r1;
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

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGameStatics4LudoisleRes build() {
            return new GetGameStatics4LudoisleRes(this.result, Long.valueOf(this.GVer), this.GStatics, this.GameLang, Integer.valueOf(this.GameGroup), super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetGameStatics4LudoisleRes> r0 = ProtoAdapter.newMessageAdapter(GetGameStatics4LudoisleRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GVER = 0L;
        DEFAULT_GAMEGROUP = 0;
    }

    public GetGameStatics4LudoisleRes(Result r8, Long r9, List<GameItemStatic> r10, String r11, Integer r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetGameStatics4LudoisleRes(Result r2, Long r3, List<GameItemStatic> r4, String r5, Integer r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.GVer = r3;
        this.GStatics = Internal.immutableCopyOf("GStatics", r4);
        this.GameLang = r5;
        this.GameGroup = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGameStatics4LudoisleRes) == true) goto L8;
        return false;
    L8:
        GetGameStatics4LudoisleRes r6 = (GetGameStatics4LudoisleRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.GVer, r6.GVer) == false) goto L21;
        if (this.GStatics.equals(r6.GStatics) == false) goto L21;
        if (Internal.equals(this.GameLang, r6.GameLang) == false) goto L21;
        if (Internal.equals(this.GameGroup, r6.GameGroup) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.GVer;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.GStatics.hashCode()) * 37;
        String r9 = this.GameLang;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.GameGroup;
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
        r0.result = this.result;
        r0.GVer = this.GVer.longValue();
        r0.GStatics = Internal.copyOf(this.GStatics);
        r0.GameLang = this.GameLang;
        r0.GameGroup = this.GameGroup.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
