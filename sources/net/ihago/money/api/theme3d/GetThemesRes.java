package net.ihago.money.api.theme3d;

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
public final class GetThemesRes extends AndroidMessage<GetThemesRes, Builder> {
    public static final ProtoAdapter<GetThemesRes> ADAPTER = null;
    public static final Parcelable.Creator<GetThemesRes> CREATOR = null;
    public static final Long DEFAULT_CRYSTAL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long crystal;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.money.api.theme3d.ThemeRecBanner#ADAPTER", label = WireField.Label.REPEATED, tag = 20)
    public final List<ThemeRecBanner> theme_rec;

    @WireField(adapter = "net.ihago.money.api.theme3d.ThemeInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<ThemeInfo> themes;

    public static final class Builder extends Message.Builder<GetThemesRes, Builder> {
        public long crystal;
        public Result result;
        public List<ThemeRecBanner> theme_rec;
        public List<ThemeInfo> themes;

        public Builder() {
            this.themes = Internal.newMutableList();
            this.theme_rec = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetThemesRes build() {
            return new GetThemesRes(this.result, this.themes, Long.valueOf(this.crystal), this.theme_rec, super.buildUnknownFields());
        }

        public Builder crystal(Long r3) {
            this.crystal = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder theme_rec(List<ThemeRecBanner> r1) {
            Internal.checkElementsNotNull(r1);
            this.theme_rec = r1;
            return this;
        }

        public Builder themes(List<ThemeInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.themes = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetThemesRes> r0 = ProtoAdapter.newMessageAdapter(GetThemesRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CRYSTAL = 0L;
    }

    public GetThemesRes(Result r7, List<ThemeInfo> r8, Long r9, List<ThemeRecBanner> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetThemesRes(Result r2, List<ThemeInfo> r3, Long r4, List<ThemeRecBanner> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.themes = Internal.immutableCopyOf("themes", r3);
        this.crystal = r4;
        this.theme_rec = Internal.immutableCopyOf("theme_rec", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetThemesRes) == true) goto L8;
        return false;
    L8:
        GetThemesRes r6 = (GetThemesRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (this.themes.equals(r6.themes) == false) goto L19;
        if (Internal.equals(this.crystal, r6.crystal) == false) goto L19;
        if (this.theme_rec.equals(r6.theme_rec) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.themes.hashCode()) * 37;
        Long r6 = this.crystal;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.theme_rec.hashCode();
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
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
        r0.themes = Internal.copyOf(this.themes);
        r0.crystal = this.crystal.longValue();
        r0.theme_rec = Internal.copyOf(this.theme_rec);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
