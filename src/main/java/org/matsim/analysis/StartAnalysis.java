package org.matsim.analysis;

import java.util.Map;

import org.matsim.api.core.v01.Id;
import org.matsim.api.core.v01.network.Link;
import org.matsim.core.api.experimental.events.EventsManager;
import org.matsim.core.events.EventsUtils;

public class StartAnalysis {

    public static void main(String[] args) {
        
        // Id targetLinkId = Id.createLinkId("1256928910007f");
        var handler = new LinkCounterHandler();
        var histogramhandler = new HistogramHandler();

        var manager = EventsUtils.createEventsManager();  
        manager.addHandler(handler);
        manager.addHandler(histogramhandler);
        
        EventsUtils.readEvents(manager, "E:\\MATSIM\\matsim_repo\\matsim-serengeti-park-hodenhagen-jc\\scenarios\\serengeti-park-v1.0\\output\\output-serengeti-park-v1.0-run1\\serengeti-park-v1.0-run1.output_events.xml.gz");

        System.out.println(handler.counter);
        for (Map.Entry<String,Integer> entry: histogramhandler.histogram.entrySet()) {
            System.out.println("Hour " + entry.getKey() + ": " + entry.getValue());
        }
    }

}
