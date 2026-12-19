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
public final class MultiModeInfo extends AndroidMessage<MultiModeInfo, Builder> {
    public static final ProtoAdapter<MultiModeInfo> ADAPTER = null;
    public static final Parcelable.Creator<MultiModeInfo> CREATOR = null;
    public static final String DEFAULT_BGCOLOR = "";
    public static final String DEFAULT_IMBGURL = "";
    public static final String DEFAULT_MATCHBGURL = "";
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String BgColor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String ImBgURL;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String MatchBgURL;

    @WireField(adapter = "net.ihago.rec.srv.home.MultiModeConf#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<MultiModeConf> MultiModes;
    private boolean __isDefaultInstance;

    public static final class Builder extends Message.Builder<MultiModeInfo, Builder> {
        public String BgColor;
        public String ImBgURL;
        public String MatchBgURL;
        public List<MultiModeConf> MultiModes;

        public Builder() {
            this.MultiModes = Internal.newMutableList();
        }

        public Builder BgColor(String r1) {
            this.BgColor = r1;
            return this;
        }

        public Builder ImBgURL(String r1) {
            this.ImBgURL = r1;
            return this;
        }

        public Builder MatchBgURL(String r1) {
            this.MatchBgURL = r1;
            return this;
        }

        public Builder MultiModes(List<MultiModeConf> r1) {
            Internal.checkElementsNotNull(r1);
            this.MultiModes = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MultiModeInfo build() {
            return new MultiModeInfo(this.ImBgURL, this.MatchBgURL, this.BgColor, this.MultiModes, super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<MultiModeInfo> r0 = ProtoAdapter.newMessageAdapter(MultiModeInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public MultiModeInfo(String r7, String r8, String r9, List<MultiModeConf> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public MultiModeInfo(String r2, String r3, String r4, List<MultiModeConf> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.ImBgURL = r2;
        this.MatchBgURL = r3;
        this.BgColor = r4;
        this.MultiModes = Internal.immutableCopyOf("MultiModes", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MultiModeInfo) == true) goto L8;
        return false;
    L8:
        MultiModeInfo r6 = (MultiModeInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.ImBgURL, r6.ImBgURL) == false) goto L19;
        if (Internal.equals(this.MatchBgURL, r6.MatchBgURL) == false) goto L19;
        if (Internal.equals(this.BgColor, r6.BgColor) == false) goto L19;
        if (this.MultiModes.equals(r6.MultiModes) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.ImBgURL;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.MatchBgURL;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.BgColor;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this.MultiModes.hashCode();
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
        r0.ImBgURL = this.ImBgURL;
        r0.MatchBgURL = this.MatchBgURL;
        r0.BgColor = this.BgColor;
        r0.MultiModes = Internal.copyOf(this.MultiModes);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
