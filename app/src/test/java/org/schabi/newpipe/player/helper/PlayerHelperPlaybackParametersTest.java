package org.schabi.newpipe.player.helper;

import com.google.android.exoplayer2.PlaybackParameters;

import org.junit.Test;
import org.schabi.newpipe.extractor.stream.StreamType;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;

public class PlayerHelperPlaybackParametersTest {

    private static final float DELTA = 0.0001f;
    private static final PlaybackParameters SAVED_PARAMETERS =
            new PlaybackParameters(2.5f, 1.25f);

    @Test
    public void getEffectivePlaybackParametersIgnoresSavedConfigForLivestreams() {
        assertEffectiveIsDefault(StreamType.LIVE_STREAM);
        assertEffectiveIsDefault(StreamType.AUDIO_LIVE_STREAM);
    }

    @Test
    public void getEffectivePlaybackParametersKeepsSavedConfigForNonLivestreams() {
        assertEffectiveIsSaved(StreamType.VIDEO_STREAM);
        assertEffectiveIsSaved(StreamType.AUDIO_STREAM);
        // Ended livestreams are on-demand streams: the saved config applies to them.
        assertEffectiveIsSaved(StreamType.POST_LIVE_STREAM);
        assertEffectiveIsSaved(StreamType.POST_LIVE_AUDIO_STREAM);
        assertEffectiveIsSaved(null);
    }

    private void assertEffectiveIsDefault(final StreamType streamType) {
        final PlaybackParameters effective = PlayerHelper.getEffectivePlaybackParameters(
                SAVED_PARAMETERS, streamType);
        assertEquals(PlaybackParameters.DEFAULT.speed, effective.speed, DELTA);
        assertEquals(PlaybackParameters.DEFAULT.pitch, effective.pitch, DELTA);
    }

    private void assertEffectiveIsSaved(final StreamType streamType) {
        final PlaybackParameters effective = PlayerHelper.getEffectivePlaybackParameters(
                SAVED_PARAMETERS, streamType);
        assertSame(SAVED_PARAMETERS, effective);
        assertEquals(SAVED_PARAMETERS.speed, effective.speed, DELTA);
        assertEquals(SAVED_PARAMETERS.pitch, effective.pitch, DELTA);
    }
}
