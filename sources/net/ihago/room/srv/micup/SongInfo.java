package net.ihago.room.srv.micup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SongInfo extends AndroidMessage<SongInfo, Builder> {
    public static final ProtoAdapter<SongInfo> ADAPTER = null;
    public static final Parcelable.Creator<SongInfo> CREATOR = null;
    public static final String DEFAULT_AUDIO_URL = "";
    public static final String DEFAULT_SINGER = "";
    public static final String DEFAULT_SONG_ID = "";
    public static final String DEFAULT_TITLE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String audio_url;

    @WireField(adapter = "net.ihago.room.srv.micup.ExtendInfo#ADAPTER", tag = 7)
    public final ExtendInfo extra;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 5)
    public final List<String> post_lyric;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 4)
    public final List<String> pre_lyric;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String singer;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String song_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String title;

    public static final class Builder extends Message.Builder<SongInfo, Builder> {
        public String audio_url;
        public ExtendInfo extra;
        public List<String> post_lyric;
        public List<String> pre_lyric;
        public String singer;
        public String song_id;
        public String title;

        public Builder() {
            this.pre_lyric = Internal.newMutableList();
            this.post_lyric = Internal.newMutableList();
        }

        public Builder audio_url(String r1) {
            this.audio_url = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SongInfo build() {
            return new SongInfo(this.song_id, this.singer, this.audio_url, this.pre_lyric, this.post_lyric, this.title, this.extra, super.buildUnknownFields());
        }

        public Builder extra(ExtendInfo r1) {
            this.extra = r1;
            return this;
        }

        public Builder post_lyric(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.post_lyric = r1;
            return this;
        }

        public Builder pre_lyric(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.pre_lyric = r1;
            return this;
        }

        public Builder singer(String r1) {
            this.singer = r1;
            return this;
        }

        public Builder song_id(String r1) {
            this.song_id = r1;
            return this;
        }

        public Builder title(String r1) {
            this.title = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SongInfo> r0 = ProtoAdapter.newMessageAdapter(SongInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public SongInfo(String r10, String r11, String r12, List<String> r13, List<String> r14, String r15, ExtendInfo r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public SongInfo(String r2, String r3, String r4, List<String> r5, List<String> r6, String r7, ExtendInfo r8, ByteString r9) {
        super(ADAPTER, r9);
        this.song_id = r2;
        this.singer = r3;
        this.audio_url = r4;
        this.pre_lyric = Internal.immutableCopyOf("pre_lyric", r5);
        this.post_lyric = Internal.immutableCopyOf("post_lyric", r6);
        this.title = r7;
        this.extra = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SongInfo) == true) goto L8;
        return false;
    L8:
        SongInfo r6 = (SongInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.song_id, r6.song_id) == false) goto L25;
        if (Internal.equals(this.singer, r6.singer) == false) goto L25;
        if (Internal.equals(this.audio_url, r6.audio_url) == false) goto L25;
        if (this.pre_lyric.equals(r6.pre_lyric) == false) goto L25;
        if (this.post_lyric.equals(r6.post_lyric) == false) goto L25;
        if (Internal.equals(this.title, r6.title) == false) goto L25;
        if (Internal.equals(this.extra, r6.extra) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.song_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.singer;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.audio_url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((((r8 + r10) * 37) + this.pre_lyric.hashCode()) * 37) + this.post_lyric.hashCode()) * 37;
        String r12 = this.title;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        ExtendInfo r15 = this.extra;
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
        r0.song_id = this.song_id;
        r0.singer = this.singer;
        r0.audio_url = this.audio_url;
        r0.pre_lyric = Internal.copyOf(this.pre_lyric);
        r0.post_lyric = Internal.copyOf(this.post_lyric);
        r0.title = this.title;
        r0.extra = this.extra;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
