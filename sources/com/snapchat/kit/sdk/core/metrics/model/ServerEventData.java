package com.snapchat.kit.sdk.core.metrics.model;

import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import okio.ByteString;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public final class ServerEventData extends Message<ServerEventData, Builder> {
    public static final ProtoAdapter<ServerEventData> ADAPTER = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.BitmojiKitCreateAvatarTap#ADAPTER", tag = 36)
    public final BitmojiKitCreateAvatarTap bitmoji_kit_create_avatar_tap;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.BitmojiKitPermissionUpdate#ADAPTER", tag = 39)
    public final BitmojiKitPermissionUpdate bitmoji_kit_permission_update;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.BitmojiKitPreviewIconChange#ADAPTER", tag = 77)
    public final BitmojiKitPreviewIconChange bitmoji_kit_preview_icon_change;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.BitmojiKitSearch#ADAPTER", tag = 33)
    public final BitmojiKitSearch bitmoji_kit_search;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.BitmojiKitShare#ADAPTER", tag = TJ.FLAG_FORCESSE2)
    public final BitmojiKitShare bitmoji_kit_share;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.BitmojiKitSnapchatLinkSuccess#ADAPTER", tag = 35)
    public final BitmojiKitSnapchatLinkSuccess bitmoji_kit_snapchat_link_success;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.BitmojiKitSnapchatLinkTap#ADAPTER", tag = 34)
    public final BitmojiKitSnapchatLinkTap bitmoji_kit_snapchat_link_tap;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.BitmojiKitStickerPickerClose#ADAPTER", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final BitmojiKitStickerPickerClose bitmoji_kit_sticker_picker_close;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.BitmojiKitStickerPickerMount#ADAPTER", tag = 73)
    public final BitmojiKitStickerPickerMount bitmoji_kit_sticker_picker_mount;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.BitmojiKitStickerPickerOpen#ADAPTER", tag = 30)
    public final BitmojiKitStickerPickerOpen bitmoji_kit_sticker_picker_open;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.CreativeKitShareComplete#ADAPTER", tag = AvailableCode.HMS_IS_SPOOF)
    public final CreativeKitShareComplete creative_kit_share_complete;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.CreativeKitShareStart#ADAPTER", tag = AvailableCode.APP_IS_BACKGROUND_OR_LOCKED)
    public final CreativeKitShareStart creative_kit_share_start;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.KitHeartbeat#ADAPTER", tag = 76)
    public final KitHeartbeat kit_heartbeat;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.LoginKitAuthComplete#ADAPTER", tag = 38)
    public final LoginKitAuthComplete login_kit_auth_complete;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.LoginKitAuthStart#ADAPTER", tag = 37)
    public final LoginKitAuthStart login_kit_auth_start;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.StoryKitSnapPlayback#ADAPTER", tag = 120)
    public final StoryKitSnapPlayback story_kit_snap_playback;

    @WireField(adapter = "com.snapchat.kit.sdk.core.metrics.model.StoryKitSnapPlaybackPlayerSession#ADAPTER", tag = 121)
    public final StoryKitSnapPlaybackPlayerSession story_kit_snap_playback_player_session;

    public static final class Builder extends Message.Builder<ServerEventData, Builder> {
        public BitmojiKitCreateAvatarTap bitmoji_kit_create_avatar_tap;
        public BitmojiKitPermissionUpdate bitmoji_kit_permission_update;
        public BitmojiKitPreviewIconChange bitmoji_kit_preview_icon_change;
        public BitmojiKitSearch bitmoji_kit_search;
        public BitmojiKitShare bitmoji_kit_share;
        public BitmojiKitSnapchatLinkSuccess bitmoji_kit_snapchat_link_success;
        public BitmojiKitSnapchatLinkTap bitmoji_kit_snapchat_link_tap;
        public BitmojiKitStickerPickerClose bitmoji_kit_sticker_picker_close;
        public BitmojiKitStickerPickerMount bitmoji_kit_sticker_picker_mount;
        public BitmojiKitStickerPickerOpen bitmoji_kit_sticker_picker_open;
        public CreativeKitShareComplete creative_kit_share_complete;
        public CreativeKitShareStart creative_kit_share_start;
        public KitHeartbeat kit_heartbeat;
        public LoginKitAuthComplete login_kit_auth_complete;
        public LoginKitAuthStart login_kit_auth_start;
        public StoryKitSnapPlayback story_kit_snap_playback;
        public StoryKitSnapPlaybackPlayerSession story_kit_snap_playback_player_session;

        public Builder() {
        }

        public Builder bitmoji_kit_create_avatar_tap(BitmojiKitCreateAvatarTap r1) {
            this.bitmoji_kit_create_avatar_tap = r1;
            this.creative_kit_share_start = null;
            this.creative_kit_share_complete = null;
            this.bitmoji_kit_sticker_picker_open = null;
            this.bitmoji_kit_sticker_picker_close = null;
            this.bitmoji_kit_share = null;
            this.bitmoji_kit_search = null;
            this.bitmoji_kit_snapchat_link_tap = null;
            this.bitmoji_kit_snapchat_link_success = null;
            this.login_kit_auth_start = null;
            this.login_kit_auth_complete = null;
            this.bitmoji_kit_permission_update = null;
            this.bitmoji_kit_sticker_picker_mount = null;
            this.kit_heartbeat = null;
            this.bitmoji_kit_preview_icon_change = null;
            this.story_kit_snap_playback = null;
            this.story_kit_snap_playback_player_session = null;
            return this;
        }

        public Builder bitmoji_kit_permission_update(BitmojiKitPermissionUpdate r1) {
            this.bitmoji_kit_permission_update = r1;
            this.creative_kit_share_start = null;
            this.creative_kit_share_complete = null;
            this.bitmoji_kit_sticker_picker_open = null;
            this.bitmoji_kit_sticker_picker_close = null;
            this.bitmoji_kit_share = null;
            this.bitmoji_kit_search = null;
            this.bitmoji_kit_snapchat_link_tap = null;
            this.bitmoji_kit_snapchat_link_success = null;
            this.bitmoji_kit_create_avatar_tap = null;
            this.login_kit_auth_start = null;
            this.login_kit_auth_complete = null;
            this.bitmoji_kit_sticker_picker_mount = null;
            this.kit_heartbeat = null;
            this.bitmoji_kit_preview_icon_change = null;
            this.story_kit_snap_playback = null;
            this.story_kit_snap_playback_player_session = null;
            return this;
        }

        public Builder bitmoji_kit_preview_icon_change(BitmojiKitPreviewIconChange r1) {
            this.bitmoji_kit_preview_icon_change = r1;
            this.creative_kit_share_start = null;
            this.creative_kit_share_complete = null;
            this.bitmoji_kit_sticker_picker_open = null;
            this.bitmoji_kit_sticker_picker_close = null;
            this.bitmoji_kit_share = null;
            this.bitmoji_kit_search = null;
            this.bitmoji_kit_snapchat_link_tap = null;
            this.bitmoji_kit_snapchat_link_success = null;
            this.bitmoji_kit_create_avatar_tap = null;
            this.login_kit_auth_start = null;
            this.login_kit_auth_complete = null;
            this.bitmoji_kit_permission_update = null;
            this.bitmoji_kit_sticker_picker_mount = null;
            this.kit_heartbeat = null;
            this.story_kit_snap_playback = null;
            this.story_kit_snap_playback_player_session = null;
            return this;
        }

        public Builder bitmoji_kit_search(BitmojiKitSearch r1) {
            this.bitmoji_kit_search = r1;
            this.creative_kit_share_start = null;
            this.creative_kit_share_complete = null;
            this.bitmoji_kit_sticker_picker_open = null;
            this.bitmoji_kit_sticker_picker_close = null;
            this.bitmoji_kit_share = null;
            this.bitmoji_kit_snapchat_link_tap = null;
            this.bitmoji_kit_snapchat_link_success = null;
            this.bitmoji_kit_create_avatar_tap = null;
            this.login_kit_auth_start = null;
            this.login_kit_auth_complete = null;
            this.bitmoji_kit_permission_update = null;
            this.bitmoji_kit_sticker_picker_mount = null;
            this.kit_heartbeat = null;
            this.bitmoji_kit_preview_icon_change = null;
            this.story_kit_snap_playback = null;
            this.story_kit_snap_playback_player_session = null;
            return this;
        }

        public Builder bitmoji_kit_share(BitmojiKitShare r1) {
            this.bitmoji_kit_share = r1;
            this.creative_kit_share_start = null;
            this.creative_kit_share_complete = null;
            this.bitmoji_kit_sticker_picker_open = null;
            this.bitmoji_kit_sticker_picker_close = null;
            this.bitmoji_kit_search = null;
            this.bitmoji_kit_snapchat_link_tap = null;
            this.bitmoji_kit_snapchat_link_success = null;
            this.bitmoji_kit_create_avatar_tap = null;
            this.login_kit_auth_start = null;
            this.login_kit_auth_complete = null;
            this.bitmoji_kit_permission_update = null;
            this.bitmoji_kit_sticker_picker_mount = null;
            this.kit_heartbeat = null;
            this.bitmoji_kit_preview_icon_change = null;
            this.story_kit_snap_playback = null;
            this.story_kit_snap_playback_player_session = null;
            return this;
        }

        public Builder bitmoji_kit_snapchat_link_success(BitmojiKitSnapchatLinkSuccess r1) {
            this.bitmoji_kit_snapchat_link_success = r1;
            this.creative_kit_share_start = null;
            this.creative_kit_share_complete = null;
            this.bitmoji_kit_sticker_picker_open = null;
            this.bitmoji_kit_sticker_picker_close = null;
            this.bitmoji_kit_share = null;
            this.bitmoji_kit_search = null;
            this.bitmoji_kit_snapchat_link_tap = null;
            this.bitmoji_kit_create_avatar_tap = null;
            this.login_kit_auth_start = null;
            this.login_kit_auth_complete = null;
            this.bitmoji_kit_permission_update = null;
            this.bitmoji_kit_sticker_picker_mount = null;
            this.kit_heartbeat = null;
            this.bitmoji_kit_preview_icon_change = null;
            this.story_kit_snap_playback = null;
            this.story_kit_snap_playback_player_session = null;
            return this;
        }

        public Builder bitmoji_kit_snapchat_link_tap(BitmojiKitSnapchatLinkTap r1) {
            this.bitmoji_kit_snapchat_link_tap = r1;
            this.creative_kit_share_start = null;
            this.creative_kit_share_complete = null;
            this.bitmoji_kit_sticker_picker_open = null;
            this.bitmoji_kit_sticker_picker_close = null;
            this.bitmoji_kit_share = null;
            this.bitmoji_kit_search = null;
            this.bitmoji_kit_snapchat_link_success = null;
            this.bitmoji_kit_create_avatar_tap = null;
            this.login_kit_auth_start = null;
            this.login_kit_auth_complete = null;
            this.bitmoji_kit_permission_update = null;
            this.bitmoji_kit_sticker_picker_mount = null;
            this.kit_heartbeat = null;
            this.bitmoji_kit_preview_icon_change = null;
            this.story_kit_snap_playback = null;
            this.story_kit_snap_playback_player_session = null;
            return this;
        }

        public Builder bitmoji_kit_sticker_picker_close(BitmojiKitStickerPickerClose r1) {
            this.bitmoji_kit_sticker_picker_close = r1;
            this.creative_kit_share_start = null;
            this.creative_kit_share_complete = null;
            this.bitmoji_kit_sticker_picker_open = null;
            this.bitmoji_kit_share = null;
            this.bitmoji_kit_search = null;
            this.bitmoji_kit_snapchat_link_tap = null;
            this.bitmoji_kit_snapchat_link_success = null;
            this.bitmoji_kit_create_avatar_tap = null;
            this.login_kit_auth_start = null;
            this.login_kit_auth_complete = null;
            this.bitmoji_kit_permission_update = null;
            this.bitmoji_kit_sticker_picker_mount = null;
            this.kit_heartbeat = null;
            this.bitmoji_kit_preview_icon_change = null;
            this.story_kit_snap_playback = null;
            this.story_kit_snap_playback_player_session = null;
            return this;
        }

        public Builder bitmoji_kit_sticker_picker_mount(BitmojiKitStickerPickerMount r1) {
            this.bitmoji_kit_sticker_picker_mount = r1;
            this.creative_kit_share_start = null;
            this.creative_kit_share_complete = null;
            this.bitmoji_kit_sticker_picker_open = null;
            this.bitmoji_kit_sticker_picker_close = null;
            this.bitmoji_kit_share = null;
            this.bitmoji_kit_search = null;
            this.bitmoji_kit_snapchat_link_tap = null;
            this.bitmoji_kit_snapchat_link_success = null;
            this.bitmoji_kit_create_avatar_tap = null;
            this.login_kit_auth_start = null;
            this.login_kit_auth_complete = null;
            this.bitmoji_kit_permission_update = null;
            this.kit_heartbeat = null;
            this.bitmoji_kit_preview_icon_change = null;
            this.story_kit_snap_playback = null;
            this.story_kit_snap_playback_player_session = null;
            return this;
        }

        public Builder bitmoji_kit_sticker_picker_open(BitmojiKitStickerPickerOpen r1) {
            this.bitmoji_kit_sticker_picker_open = r1;
            this.creative_kit_share_start = null;
            this.creative_kit_share_complete = null;
            this.bitmoji_kit_sticker_picker_close = null;
            this.bitmoji_kit_share = null;
            this.bitmoji_kit_search = null;
            this.bitmoji_kit_snapchat_link_tap = null;
            this.bitmoji_kit_snapchat_link_success = null;
            this.bitmoji_kit_create_avatar_tap = null;
            this.login_kit_auth_start = null;
            this.login_kit_auth_complete = null;
            this.bitmoji_kit_permission_update = null;
            this.bitmoji_kit_sticker_picker_mount = null;
            this.kit_heartbeat = null;
            this.bitmoji_kit_preview_icon_change = null;
            this.story_kit_snap_playback = null;
            this.story_kit_snap_playback_player_session = null;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public ServerEventData build() {
            return new ServerEventData(this.creative_kit_share_start, this.creative_kit_share_complete, this.bitmoji_kit_sticker_picker_open, this.bitmoji_kit_sticker_picker_close, this.bitmoji_kit_share, this.bitmoji_kit_search, this.bitmoji_kit_snapchat_link_tap, this.bitmoji_kit_snapchat_link_success, this.bitmoji_kit_create_avatar_tap, this.login_kit_auth_start, this.login_kit_auth_complete, this.bitmoji_kit_permission_update, this.bitmoji_kit_sticker_picker_mount, this.kit_heartbeat, this.bitmoji_kit_preview_icon_change, this.story_kit_snap_playback, this.story_kit_snap_playback_player_session, super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder creative_kit_share_complete(CreativeKitShareComplete r1) {
            this.creative_kit_share_complete = r1;
            this.creative_kit_share_start = null;
            this.bitmoji_kit_sticker_picker_open = null;
            this.bitmoji_kit_sticker_picker_close = null;
            this.bitmoji_kit_share = null;
            this.bitmoji_kit_search = null;
            this.bitmoji_kit_snapchat_link_tap = null;
            this.bitmoji_kit_snapchat_link_success = null;
            this.bitmoji_kit_create_avatar_tap = null;
            this.login_kit_auth_start = null;
            this.login_kit_auth_complete = null;
            this.bitmoji_kit_permission_update = null;
            this.bitmoji_kit_sticker_picker_mount = null;
            this.kit_heartbeat = null;
            this.bitmoji_kit_preview_icon_change = null;
            this.story_kit_snap_playback = null;
            this.story_kit_snap_playback_player_session = null;
            return this;
        }

        public Builder creative_kit_share_start(CreativeKitShareStart r1) {
            this.creative_kit_share_start = r1;
            this.creative_kit_share_complete = null;
            this.bitmoji_kit_sticker_picker_open = null;
            this.bitmoji_kit_sticker_picker_close = null;
            this.bitmoji_kit_share = null;
            this.bitmoji_kit_search = null;
            this.bitmoji_kit_snapchat_link_tap = null;
            this.bitmoji_kit_snapchat_link_success = null;
            this.bitmoji_kit_create_avatar_tap = null;
            this.login_kit_auth_start = null;
            this.login_kit_auth_complete = null;
            this.bitmoji_kit_permission_update = null;
            this.bitmoji_kit_sticker_picker_mount = null;
            this.kit_heartbeat = null;
            this.bitmoji_kit_preview_icon_change = null;
            this.story_kit_snap_playback = null;
            this.story_kit_snap_playback_player_session = null;
            return this;
        }

        public Builder kit_heartbeat(KitHeartbeat r1) {
            this.kit_heartbeat = r1;
            this.creative_kit_share_start = null;
            this.creative_kit_share_complete = null;
            this.bitmoji_kit_sticker_picker_open = null;
            this.bitmoji_kit_sticker_picker_close = null;
            this.bitmoji_kit_share = null;
            this.bitmoji_kit_search = null;
            this.bitmoji_kit_snapchat_link_tap = null;
            this.bitmoji_kit_snapchat_link_success = null;
            this.bitmoji_kit_create_avatar_tap = null;
            this.login_kit_auth_start = null;
            this.login_kit_auth_complete = null;
            this.bitmoji_kit_permission_update = null;
            this.bitmoji_kit_sticker_picker_mount = null;
            this.bitmoji_kit_preview_icon_change = null;
            this.story_kit_snap_playback = null;
            this.story_kit_snap_playback_player_session = null;
            return this;
        }

        public Builder login_kit_auth_complete(LoginKitAuthComplete r1) {
            this.login_kit_auth_complete = r1;
            this.creative_kit_share_start = null;
            this.creative_kit_share_complete = null;
            this.bitmoji_kit_sticker_picker_open = null;
            this.bitmoji_kit_sticker_picker_close = null;
            this.bitmoji_kit_share = null;
            this.bitmoji_kit_search = null;
            this.bitmoji_kit_snapchat_link_tap = null;
            this.bitmoji_kit_snapchat_link_success = null;
            this.bitmoji_kit_create_avatar_tap = null;
            this.login_kit_auth_start = null;
            this.bitmoji_kit_permission_update = null;
            this.bitmoji_kit_sticker_picker_mount = null;
            this.kit_heartbeat = null;
            this.bitmoji_kit_preview_icon_change = null;
            this.story_kit_snap_playback = null;
            this.story_kit_snap_playback_player_session = null;
            return this;
        }

        public Builder login_kit_auth_start(LoginKitAuthStart r1) {
            this.login_kit_auth_start = r1;
            this.creative_kit_share_start = null;
            this.creative_kit_share_complete = null;
            this.bitmoji_kit_sticker_picker_open = null;
            this.bitmoji_kit_sticker_picker_close = null;
            this.bitmoji_kit_share = null;
            this.bitmoji_kit_search = null;
            this.bitmoji_kit_snapchat_link_tap = null;
            this.bitmoji_kit_snapchat_link_success = null;
            this.bitmoji_kit_create_avatar_tap = null;
            this.login_kit_auth_complete = null;
            this.bitmoji_kit_permission_update = null;
            this.bitmoji_kit_sticker_picker_mount = null;
            this.kit_heartbeat = null;
            this.bitmoji_kit_preview_icon_change = null;
            this.story_kit_snap_playback = null;
            this.story_kit_snap_playback_player_session = null;
            return this;
        }

        public Builder story_kit_snap_playback(StoryKitSnapPlayback r1) {
            this.story_kit_snap_playback = r1;
            this.creative_kit_share_start = null;
            this.creative_kit_share_complete = null;
            this.bitmoji_kit_sticker_picker_open = null;
            this.bitmoji_kit_sticker_picker_close = null;
            this.bitmoji_kit_share = null;
            this.bitmoji_kit_search = null;
            this.bitmoji_kit_snapchat_link_tap = null;
            this.bitmoji_kit_snapchat_link_success = null;
            this.bitmoji_kit_create_avatar_tap = null;
            this.login_kit_auth_start = null;
            this.login_kit_auth_complete = null;
            this.bitmoji_kit_permission_update = null;
            this.bitmoji_kit_sticker_picker_mount = null;
            this.kit_heartbeat = null;
            this.bitmoji_kit_preview_icon_change = null;
            this.story_kit_snap_playback_player_session = null;
            return this;
        }

        public Builder story_kit_snap_playback_player_session(StoryKitSnapPlaybackPlayerSession r1) {
            this.story_kit_snap_playback_player_session = r1;
            this.creative_kit_share_start = null;
            this.creative_kit_share_complete = null;
            this.bitmoji_kit_sticker_picker_open = null;
            this.bitmoji_kit_sticker_picker_close = null;
            this.bitmoji_kit_share = null;
            this.bitmoji_kit_search = null;
            this.bitmoji_kit_snapchat_link_tap = null;
            this.bitmoji_kit_snapchat_link_success = null;
            this.bitmoji_kit_create_avatar_tap = null;
            this.login_kit_auth_start = null;
            this.login_kit_auth_complete = null;
            this.bitmoji_kit_permission_update = null;
            this.bitmoji_kit_sticker_picker_mount = null;
            this.kit_heartbeat = null;
            this.bitmoji_kit_preview_icon_change = null;
            this.story_kit_snap_playback = null;
            return this;
        }
    }

    private static final class ProtoAdapter_ServerEventData extends ProtoAdapter<ServerEventData> {
        public ProtoAdapter_ServerEventData() {
            super(FieldEncoding.LENGTH_DELIMITED, ServerEventData.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ServerEventData decode(ProtoReader r7) throws IOException {
            Builder r0 = new Builder();
            long r1 = r7.beginMessage();
        L3:
            int r3 = r7.nextTag();
            if (r3 == (-1)) goto L34;
            if (r3 != 73) goto L8;
            r0.bitmoji_kit_sticker_picker_mount(BitmojiKitStickerPickerMount.ADAPTER.decode(r7));
            goto L3
        L8:
            if (r3 != 76) goto L10;
            r0.kit_heartbeat(KitHeartbeat.ADAPTER.decode(r7));
            goto L3
        L10:
            if (r3 != 77) goto L12;
            r0.bitmoji_kit_preview_icon_change(BitmojiKitPreviewIconChange.ADAPTER.decode(r7));
            goto L3
        L12:
            if (r3 != 120) goto L14;
            r0.story_kit_snap_playback(StoryKitSnapPlayback.ADAPTER.decode(r7));
            goto L3
        L14:
            if (r3 != 121) goto L15;
            r0.story_kit_snap_playback_player_session(StoryKitSnapPlaybackPlayerSession.ADAPTER.decode(r7));
            goto L3
        L15:
            switch(r3) {
                case 28: goto L28;
                case 29: goto L27;
                case 30: goto L26;
                case 31: goto L25;
                case 32: goto L24;
                case 33: goto L23;
                case 34: goto L22;
                case 35: goto L21;
                case 36: goto L20;
                case 37: goto L19;
                case 38: goto L18;
                case 39: goto L17;
                default: goto L16;
            };
        L17:
            r0.bitmoji_kit_permission_update(BitmojiKitPermissionUpdate.ADAPTER.decode(r7));
            goto L3
        L18:
            r0.login_kit_auth_complete(LoginKitAuthComplete.ADAPTER.decode(r7));
            goto L3
        L19:
            r0.login_kit_auth_start(LoginKitAuthStart.ADAPTER.decode(r7));
            goto L3
        L20:
            r0.bitmoji_kit_create_avatar_tap(BitmojiKitCreateAvatarTap.ADAPTER.decode(r7));
            goto L3
        L21:
            r0.bitmoji_kit_snapchat_link_success(BitmojiKitSnapchatLinkSuccess.ADAPTER.decode(r7));
            goto L3
        L22:
            r0.bitmoji_kit_snapchat_link_tap(BitmojiKitSnapchatLinkTap.ADAPTER.decode(r7));
            goto L3
        L23:
            r0.bitmoji_kit_search(BitmojiKitSearch.ADAPTER.decode(r7));
            goto L3
        L24:
            r0.bitmoji_kit_share(BitmojiKitShare.ADAPTER.decode(r7));
            goto L3
        L25:
            r0.bitmoji_kit_sticker_picker_close(BitmojiKitStickerPickerClose.ADAPTER.decode(r7));
            goto L3
        L26:
            r0.bitmoji_kit_sticker_picker_open(BitmojiKitStickerPickerOpen.ADAPTER.decode(r7));
            goto L3
        L27:
            r0.creative_kit_share_complete(CreativeKitShareComplete.ADAPTER.decode(r7));
            goto L3
        L28:
            r0.creative_kit_share_start(CreativeKitShareStart.ADAPTER.decode(r7));
            goto L3
        L16:
            FieldEncoding r4 = r7.peekFieldEncoding();
            r0.addUnknownField(r3, r4, r4.rawProtoAdapter().decode(r7));
            goto L3
        L34:
            r7.endMessage(r1);
            return r0.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ ServerEventData decode(ProtoReader r1) throws IOException {
            return decode(r1);
        }

        /* JADX INFO: renamed from: encode, reason: avoid collision after fix types in other method */
        public void encode2(ProtoWriter r4, ServerEventData r5) throws IOException {
            CreativeKitShareStart.ADAPTER.encodeWithTag(r4, 28, r5.creative_kit_share_start);
            CreativeKitShareComplete.ADAPTER.encodeWithTag(r4, 29, r5.creative_kit_share_complete);
            BitmojiKitStickerPickerOpen.ADAPTER.encodeWithTag(r4, 30, r5.bitmoji_kit_sticker_picker_open);
            BitmojiKitStickerPickerClose.ADAPTER.encodeWithTag(r4, 31, r5.bitmoji_kit_sticker_picker_close);
            BitmojiKitShare.ADAPTER.encodeWithTag(r4, 32, r5.bitmoji_kit_share);
            BitmojiKitSearch.ADAPTER.encodeWithTag(r4, 33, r5.bitmoji_kit_search);
            BitmojiKitSnapchatLinkTap.ADAPTER.encodeWithTag(r4, 34, r5.bitmoji_kit_snapchat_link_tap);
            BitmojiKitSnapchatLinkSuccess.ADAPTER.encodeWithTag(r4, 35, r5.bitmoji_kit_snapchat_link_success);
            BitmojiKitCreateAvatarTap.ADAPTER.encodeWithTag(r4, 36, r5.bitmoji_kit_create_avatar_tap);
            LoginKitAuthStart.ADAPTER.encodeWithTag(r4, 37, r5.login_kit_auth_start);
            LoginKitAuthComplete.ADAPTER.encodeWithTag(r4, 38, r5.login_kit_auth_complete);
            BitmojiKitPermissionUpdate.ADAPTER.encodeWithTag(r4, 39, r5.bitmoji_kit_permission_update);
            BitmojiKitStickerPickerMount.ADAPTER.encodeWithTag(r4, 73, r5.bitmoji_kit_sticker_picker_mount);
            KitHeartbeat.ADAPTER.encodeWithTag(r4, 76, r5.kit_heartbeat);
            BitmojiKitPreviewIconChange.ADAPTER.encodeWithTag(r4, 77, r5.bitmoji_kit_preview_icon_change);
            StoryKitSnapPlayback.ADAPTER.encodeWithTag(r4, 120, r5.story_kit_snap_playback);
            StoryKitSnapPlaybackPlayerSession.ADAPTER.encodeWithTag(r4, 121, r5.story_kit_snap_playback_player_session);
            r4.writeBytes(r5.unknownFields());
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ void encode(ProtoWriter r1, ServerEventData r2) throws IOException {
            encode2(r1, r2);
        }

        /* JADX INFO: renamed from: encodedSize, reason: avoid collision after fix types in other method */
        public int encodedSize2(ServerEventData r5) {
            return ((((((((((((((((CreativeKitShareStart.ADAPTER.encodedSizeWithTag(28, r5.creative_kit_share_start) + CreativeKitShareComplete.ADAPTER.encodedSizeWithTag(29, r5.creative_kit_share_complete)) + BitmojiKitStickerPickerOpen.ADAPTER.encodedSizeWithTag(30, r5.bitmoji_kit_sticker_picker_open)) + BitmojiKitStickerPickerClose.ADAPTER.encodedSizeWithTag(31, r5.bitmoji_kit_sticker_picker_close)) + BitmojiKitShare.ADAPTER.encodedSizeWithTag(32, r5.bitmoji_kit_share)) + BitmojiKitSearch.ADAPTER.encodedSizeWithTag(33, r5.bitmoji_kit_search)) + BitmojiKitSnapchatLinkTap.ADAPTER.encodedSizeWithTag(34, r5.bitmoji_kit_snapchat_link_tap)) + BitmojiKitSnapchatLinkSuccess.ADAPTER.encodedSizeWithTag(35, r5.bitmoji_kit_snapchat_link_success)) + BitmojiKitCreateAvatarTap.ADAPTER.encodedSizeWithTag(36, r5.bitmoji_kit_create_avatar_tap)) + LoginKitAuthStart.ADAPTER.encodedSizeWithTag(37, r5.login_kit_auth_start)) + LoginKitAuthComplete.ADAPTER.encodedSizeWithTag(38, r5.login_kit_auth_complete)) + BitmojiKitPermissionUpdate.ADAPTER.encodedSizeWithTag(39, r5.bitmoji_kit_permission_update)) + BitmojiKitStickerPickerMount.ADAPTER.encodedSizeWithTag(73, r5.bitmoji_kit_sticker_picker_mount)) + KitHeartbeat.ADAPTER.encodedSizeWithTag(76, r5.kit_heartbeat)) + BitmojiKitPreviewIconChange.ADAPTER.encodedSizeWithTag(77, r5.bitmoji_kit_preview_icon_change)) + StoryKitSnapPlayback.ADAPTER.encodedSizeWithTag(120, r5.story_kit_snap_playback)) + StoryKitSnapPlaybackPlayerSession.ADAPTER.encodedSizeWithTag(121, r5.story_kit_snap_playback_player_session)) + r5.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ int encodedSize(ServerEventData r1) {
            return encodedSize2(r1);
        }

        /* JADX INFO: renamed from: redact, reason: avoid collision after fix types in other method */
        public ServerEventData redact2(ServerEventData r3) {
            Builder r4 = r3.newBuilder();
            CreativeKitShareStart r0 = r4.creative_kit_share_start;
            if (r0 == null) goto L5;
            r4.creative_kit_share_start = CreativeKitShareStart.ADAPTER.redact(r0);
        L5:
            CreativeKitShareComplete r1 = r4.creative_kit_share_complete;
            if (r1 == null) goto L8;
            r4.creative_kit_share_complete = CreativeKitShareComplete.ADAPTER.redact(r1);
        L8:
            BitmojiKitStickerPickerOpen r2 = r4.bitmoji_kit_sticker_picker_open;
            if (r2 == null) goto L11;
            r4.bitmoji_kit_sticker_picker_open = BitmojiKitStickerPickerOpen.ADAPTER.redact(r2);
        L11:
            BitmojiKitStickerPickerClose r5 = r4.bitmoji_kit_sticker_picker_close;
            if (r5 == null) goto L14;
            r4.bitmoji_kit_sticker_picker_close = BitmojiKitStickerPickerClose.ADAPTER.redact(r5);
        L14:
            BitmojiKitShare r6 = r4.bitmoji_kit_share;
            if (r6 == null) goto L17;
            r4.bitmoji_kit_share = BitmojiKitShare.ADAPTER.redact(r6);
        L17:
            BitmojiKitSearch r7 = r4.bitmoji_kit_search;
            if (r7 == null) goto L20;
            r4.bitmoji_kit_search = BitmojiKitSearch.ADAPTER.redact(r7);
        L20:
            BitmojiKitSnapchatLinkTap r8 = r4.bitmoji_kit_snapchat_link_tap;
            if (r8 == null) goto L23;
            r4.bitmoji_kit_snapchat_link_tap = BitmojiKitSnapchatLinkTap.ADAPTER.redact(r8);
        L23:
            BitmojiKitSnapchatLinkSuccess r9 = r4.bitmoji_kit_snapchat_link_success;
            if (r9 == null) goto L26;
            r4.bitmoji_kit_snapchat_link_success = BitmojiKitSnapchatLinkSuccess.ADAPTER.redact(r9);
        L26:
            BitmojiKitCreateAvatarTap r10 = r4.bitmoji_kit_create_avatar_tap;
            if (r10 == null) goto L29;
            r4.bitmoji_kit_create_avatar_tap = BitmojiKitCreateAvatarTap.ADAPTER.redact(r10);
        L29:
            LoginKitAuthStart r11 = r4.login_kit_auth_start;
            if (r11 == null) goto L32;
            r4.login_kit_auth_start = LoginKitAuthStart.ADAPTER.redact(r11);
        L32:
            LoginKitAuthComplete r12 = r4.login_kit_auth_complete;
            if (r12 == null) goto L35;
            r4.login_kit_auth_complete = LoginKitAuthComplete.ADAPTER.redact(r12);
        L35:
            BitmojiKitPermissionUpdate r13 = r4.bitmoji_kit_permission_update;
            if (r13 == null) goto L38;
            r4.bitmoji_kit_permission_update = BitmojiKitPermissionUpdate.ADAPTER.redact(r13);
        L38:
            BitmojiKitStickerPickerMount r14 = r4.bitmoji_kit_sticker_picker_mount;
            if (r14 == null) goto L41;
            r4.bitmoji_kit_sticker_picker_mount = BitmojiKitStickerPickerMount.ADAPTER.redact(r14);
        L41:
            KitHeartbeat r15 = r4.kit_heartbeat;
            if (r15 == null) goto L44;
            r4.kit_heartbeat = KitHeartbeat.ADAPTER.redact(r15);
        L44:
            BitmojiKitPreviewIconChange r16 = r4.bitmoji_kit_preview_icon_change;
            if (r16 == null) goto L47;
            r4.bitmoji_kit_preview_icon_change = BitmojiKitPreviewIconChange.ADAPTER.redact(r16);
        L47:
            StoryKitSnapPlayback r17 = r4.story_kit_snap_playback;
            if (r17 == null) goto L50;
            r4.story_kit_snap_playback = StoryKitSnapPlayback.ADAPTER.redact(r17);
        L50:
            StoryKitSnapPlaybackPlayerSession r18 = r4.story_kit_snap_playback_player_session;
            if (r18 == null) goto L53;
            r4.story_kit_snap_playback_player_session = StoryKitSnapPlaybackPlayerSession.ADAPTER.redact(r18);
        L53:
            r4.clearUnknownFields();
            return r4.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ ServerEventData redact(ServerEventData r1) {
            return redact2(r1);
        }
    }

    static {
        ADAPTER = new ProtoAdapter_ServerEventData();
    }

    public ServerEventData(CreativeKitShareStart r20, CreativeKitShareComplete r21, BitmojiKitStickerPickerOpen r22, BitmojiKitStickerPickerClose r23, BitmojiKitShare r24, BitmojiKitSearch r25, BitmojiKitSnapchatLinkTap r26, BitmojiKitSnapchatLinkSuccess r27, BitmojiKitCreateAvatarTap r28, LoginKitAuthStart r29, LoginKitAuthComplete r30, BitmojiKitPermissionUpdate r31, BitmojiKitStickerPickerMount r32, KitHeartbeat r33, BitmojiKitPreviewIconChange r34, StoryKitSnapPlayback r35, StoryKitSnapPlaybackPlayerSession r36) {
        this(r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, ByteString.EMPTY);
    }

    public ServerEventData(CreativeKitShareStart r18, CreativeKitShareComplete r19, BitmojiKitStickerPickerOpen r20, BitmojiKitStickerPickerClose r21, BitmojiKitShare r22, BitmojiKitSearch r23, BitmojiKitSnapchatLinkTap r24, BitmojiKitSnapchatLinkSuccess r25, BitmojiKitCreateAvatarTap r26, LoginKitAuthStart r27, LoginKitAuthComplete r28, BitmojiKitPermissionUpdate r29, BitmojiKitStickerPickerMount r30, KitHeartbeat r31, BitmojiKitPreviewIconChange r32, StoryKitSnapPlayback r33, StoryKitSnapPlaybackPlayerSession r34, ByteString r35) {
        super(ADAPTER, r35);
        if (Internal.countNonNull(r18, r19, r20, r21, new Object[]{r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34}) > 1) goto L7;
        this.creative_kit_share_start = r18;
        this.creative_kit_share_complete = r19;
        this.bitmoji_kit_sticker_picker_open = r20;
        this.bitmoji_kit_sticker_picker_close = r21;
        this.bitmoji_kit_share = r22;
        this.bitmoji_kit_search = r23;
        this.bitmoji_kit_snapchat_link_tap = r24;
        this.bitmoji_kit_snapchat_link_success = r25;
        this.bitmoji_kit_create_avatar_tap = r26;
        this.login_kit_auth_start = r27;
        this.login_kit_auth_complete = r28;
        this.bitmoji_kit_permission_update = r29;
        this.bitmoji_kit_sticker_picker_mount = r30;
        this.kit_heartbeat = r31;
        this.bitmoji_kit_preview_icon_change = r32;
        this.story_kit_snap_playback = r33;
        this.story_kit_snap_playback_player_session = r34;
        return;
    L7:
        throw new IllegalArgumentException("at most one of creative_kit_share_start, creative_kit_share_complete, bitmoji_kit_sticker_picker_open, bitmoji_kit_sticker_picker_close, bitmoji_kit_share, bitmoji_kit_search, bitmoji_kit_snapchat_link_tap, bitmoji_kit_snapchat_link_success, bitmoji_kit_create_avatar_tap, login_kit_auth_start, login_kit_auth_complete, bitmoji_kit_permission_update, bitmoji_kit_sticker_picker_mount, kit_heartbeat, bitmoji_kit_preview_icon_change, story_kit_snap_playback, story_kit_snap_playback_player_session may be non-null");
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ServerEventData) == true) goto L8;
        return false;
    L8:
        ServerEventData r6 = (ServerEventData) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L45:
        return false;
    L11:
        if (Internal.equals(this.creative_kit_share_start, r6.creative_kit_share_start) == false) goto L45;
        if (Internal.equals(this.creative_kit_share_complete, r6.creative_kit_share_complete) == false) goto L45;
        if (Internal.equals(this.bitmoji_kit_sticker_picker_open, r6.bitmoji_kit_sticker_picker_open) == false) goto L45;
        if (Internal.equals(this.bitmoji_kit_sticker_picker_close, r6.bitmoji_kit_sticker_picker_close) == false) goto L45;
        if (Internal.equals(this.bitmoji_kit_share, r6.bitmoji_kit_share) == false) goto L45;
        if (Internal.equals(this.bitmoji_kit_search, r6.bitmoji_kit_search) == false) goto L45;
        if (Internal.equals(this.bitmoji_kit_snapchat_link_tap, r6.bitmoji_kit_snapchat_link_tap) == false) goto L45;
        if (Internal.equals(this.bitmoji_kit_snapchat_link_success, r6.bitmoji_kit_snapchat_link_success) == false) goto L45;
        if (Internal.equals(this.bitmoji_kit_create_avatar_tap, r6.bitmoji_kit_create_avatar_tap) == false) goto L45;
        if (Internal.equals(this.login_kit_auth_start, r6.login_kit_auth_start) == false) goto L45;
        if (Internal.equals(this.login_kit_auth_complete, r6.login_kit_auth_complete) == false) goto L45;
        if (Internal.equals(this.bitmoji_kit_permission_update, r6.bitmoji_kit_permission_update) == false) goto L45;
        if (Internal.equals(this.bitmoji_kit_sticker_picker_mount, r6.bitmoji_kit_sticker_picker_mount) == false) goto L45;
        if (Internal.equals(this.kit_heartbeat, r6.kit_heartbeat) == false) goto L45;
        if (Internal.equals(this.bitmoji_kit_preview_icon_change, r6.bitmoji_kit_preview_icon_change) == false) goto L45;
        if (Internal.equals(this.story_kit_snap_playback, r6.story_kit_snap_playback) == false) goto L45;
        if (Internal.equals(this.story_kit_snap_playback_player_session, r6.story_kit_snap_playback_player_session) == false) goto L45;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L73;
        int r1 = unknownFields().hashCode() * 37;
        CreativeKitShareStart r2 = this.creative_kit_share_start;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        CreativeKitShareComplete r6 = this.creative_kit_share_complete;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        BitmojiKitStickerPickerOpen r9 = this.bitmoji_kit_sticker_picker_open;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        BitmojiKitStickerPickerClose r12 = this.bitmoji_kit_sticker_picker_close;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        BitmojiKitShare r15 = this.bitmoji_kit_share;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        BitmojiKitSearch r18 = this.bitmoji_kit_search;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        BitmojiKitSnapchatLinkTap r21 = this.bitmoji_kit_snapchat_link_tap;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        BitmojiKitSnapchatLinkSuccess r24 = this.bitmoji_kit_snapchat_link_success;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        BitmojiKitCreateAvatarTap r27 = this.bitmoji_kit_create_avatar_tap;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        LoginKitAuthStart r30 = this.login_kit_auth_start;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        LoginKitAuthComplete r33 = this.login_kit_auth_complete;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        BitmojiKitPermissionUpdate r36 = this.bitmoji_kit_permission_update;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        BitmojiKitStickerPickerMount r39 = this.bitmoji_kit_sticker_picker_mount;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        KitHeartbeat r42 = this.kit_heartbeat;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        BitmojiKitPreviewIconChange r45 = this.bitmoji_kit_preview_icon_change;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        StoryKitSnapPlayback r48 = this.story_kit_snap_playback;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        StoryKitSnapPlaybackPlayerSession r51 = this.story_kit_snap_playback_player_session;
        if (r51 == null) goto L71;
        r3 = r51.hashCode();
    L71:
        int r52 = r50 + r3;
        this.hashCode = r52;
        return r52;
    L67:
        r49 = 0;
        goto L68
    L63:
        r46 = 0;
        goto L64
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
    L73:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.creative_kit_share_start = this.creative_kit_share_start;
        r0.creative_kit_share_complete = this.creative_kit_share_complete;
        r0.bitmoji_kit_sticker_picker_open = this.bitmoji_kit_sticker_picker_open;
        r0.bitmoji_kit_sticker_picker_close = this.bitmoji_kit_sticker_picker_close;
        r0.bitmoji_kit_share = this.bitmoji_kit_share;
        r0.bitmoji_kit_search = this.bitmoji_kit_search;
        r0.bitmoji_kit_snapchat_link_tap = this.bitmoji_kit_snapchat_link_tap;
        r0.bitmoji_kit_snapchat_link_success = this.bitmoji_kit_snapchat_link_success;
        r0.bitmoji_kit_create_avatar_tap = this.bitmoji_kit_create_avatar_tap;
        r0.login_kit_auth_start = this.login_kit_auth_start;
        r0.login_kit_auth_complete = this.login_kit_auth_complete;
        r0.bitmoji_kit_permission_update = this.bitmoji_kit_permission_update;
        r0.bitmoji_kit_sticker_picker_mount = this.bitmoji_kit_sticker_picker_mount;
        r0.kit_heartbeat = this.kit_heartbeat;
        r0.bitmoji_kit_preview_icon_change = this.bitmoji_kit_preview_icon_change;
        r0.story_kit_snap_playback = this.story_kit_snap_playback;
        r0.story_kit_snap_playback_player_session = this.story_kit_snap_playback_player_session;
        r0.addUnknownFields(unknownFields());
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        if (this.creative_kit_share_start == null) goto L6;
        r0.append(", creative_kit_share_start=");
        r0.append(this.creative_kit_share_start);
    L6:
        if (this.creative_kit_share_complete == null) goto L9;
        r0.append(", creative_kit_share_complete=");
        r0.append(this.creative_kit_share_complete);
    L9:
        if (this.bitmoji_kit_sticker_picker_open == null) goto L12;
        r0.append(", bitmoji_kit_sticker_picker_open=");
        r0.append(this.bitmoji_kit_sticker_picker_open);
    L12:
        if (this.bitmoji_kit_sticker_picker_close == null) goto L15;
        r0.append(", bitmoji_kit_sticker_picker_close=");
        r0.append(this.bitmoji_kit_sticker_picker_close);
    L15:
        if (this.bitmoji_kit_share == null) goto L18;
        r0.append(", bitmoji_kit_share=");
        r0.append(this.bitmoji_kit_share);
    L18:
        if (this.bitmoji_kit_search == null) goto L21;
        r0.append(", bitmoji_kit_search=");
        r0.append(this.bitmoji_kit_search);
    L21:
        if (this.bitmoji_kit_snapchat_link_tap == null) goto L24;
        r0.append(", bitmoji_kit_snapchat_link_tap=");
        r0.append(this.bitmoji_kit_snapchat_link_tap);
    L24:
        if (this.bitmoji_kit_snapchat_link_success == null) goto L27;
        r0.append(", bitmoji_kit_snapchat_link_success=");
        r0.append(this.bitmoji_kit_snapchat_link_success);
    L27:
        if (this.bitmoji_kit_create_avatar_tap == null) goto L30;
        r0.append(", bitmoji_kit_create_avatar_tap=");
        r0.append(this.bitmoji_kit_create_avatar_tap);
    L30:
        if (this.login_kit_auth_start == null) goto L33;
        r0.append(", login_kit_auth_start=");
        r0.append(this.login_kit_auth_start);
    L33:
        if (this.login_kit_auth_complete == null) goto L36;
        r0.append(", login_kit_auth_complete=");
        r0.append(this.login_kit_auth_complete);
    L36:
        if (this.bitmoji_kit_permission_update == null) goto L39;
        r0.append(", bitmoji_kit_permission_update=");
        r0.append(this.bitmoji_kit_permission_update);
    L39:
        if (this.bitmoji_kit_sticker_picker_mount == null) goto L42;
        r0.append(", bitmoji_kit_sticker_picker_mount=");
        r0.append(this.bitmoji_kit_sticker_picker_mount);
    L42:
        if (this.kit_heartbeat == null) goto L45;
        r0.append(", kit_heartbeat=");
        r0.append(this.kit_heartbeat);
    L45:
        if (this.bitmoji_kit_preview_icon_change == null) goto L48;
        r0.append(", bitmoji_kit_preview_icon_change=");
        r0.append(this.bitmoji_kit_preview_icon_change);
    L48:
        if (this.story_kit_snap_playback == null) goto L51;
        r0.append(", story_kit_snap_playback=");
        r0.append(this.story_kit_snap_playback);
    L51:
        if (this.story_kit_snap_playback_player_session == null) goto L53;
        r0.append(", story_kit_snap_playback_player_session=");
        r0.append(this.story_kit_snap_playback_player_session);
    L53:
        StringBuilder r1 = r0.replace(0, 2, "ServerEventData{");
        r1.append('}');
        return r1.toString();
    }
}
