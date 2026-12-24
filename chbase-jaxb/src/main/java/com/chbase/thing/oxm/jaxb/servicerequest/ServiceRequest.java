package com.chbase.thing.oxm.jaxb.servicerequest;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;
import java.util.List;
import java.util.ArrayList;

import com.chbase.thing.oxm.jaxb.base.CodableValue;
import com.chbase.thing.oxm.jaxb.base.Person;
import com.chbase.thing.oxm.jaxb.dates.DateTime;
import com.chbase.thing.oxm.jaxb.base.Order;

/**
 * 
 * <pre>
 * &lt;?xml version="1.0" encoding="UTF-8"?&gt;&lt;summary xmlns="http://www.w3.org/2001/XMLSchema" xmlns:d="urn:com.microsoft.wc.dates" xmlns:servicerequest="urn:com.microsoft.wc.thing.servicerequest" xmlns:t="urn:com.microsoft.wc.thing.types"&gt;
 *                         A service request representing a laboratory requisition.
 *                     &lt;/summary&gt;
 * </pre>
 * 
 * <pre>
 * &lt;?xml version="1.0" encoding="UTF-8"?&gt;&lt;remarks xmlns="http://www.w3.org/2001/XMLSchema" xmlns:d="urn:com.microsoft.wc.dates" xmlns:servicerequest="urn:com.microsoft.wc.thing.servicerequest" xmlns:t="urn:com.microsoft.wc.thing.types"&gt;
 *                         This type contains information required to support a service
 *                         request for laboratory orders, including ordering details,
 *                         status, priority, and the individual requested orders.
 *                     &lt;/remarks&gt;
 * </pre>
 * 
 * 
 * <p>
 * Java class for anonymous complex type.
 * 
 * <p>
 * The following schema fragment specifies the expected content contained within
 * this class.
 * 
 * <pre>
 * &lt;complexType>
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="ordered-date" type="{urn:com.microsoft.wc.dates}date-time" minOccurs="0" maxOccurs="1"/>
 *         &lt;element name="order-reason" type="{urn:com.microsoft.wc.thing.types}codable-value" minOccurs="0" maxOccurs="1"/>
 *         &lt;element name="ordering-provider" type="{urn:com.microsoft.wc.thing.types}person" minOccurs="0" maxOccurs="1"/>
 *         &lt;element name="category" type="{urn:com.microsoft.wc.thing.types}codable-value" minOccurs="0" maxOccurs="1"/>
 *         &lt;element name="status" type="{urn:com.microsoft.wc.thing.types}codable-value" minOccurs="1" maxOccurs="1"/>
 *         &lt;element name="priority" type="{urn:com.microsoft.wc.thing.types}codable-value" minOccurs="0" maxOccurs="1"/>
 *         &lt;element name="orders" type="{urn:com.microsoft.wc.thing.types}order" minOccurs="0" maxOccurs="unbounded"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "orderedDate", "orderReason", "orderingProvider", "category", "status", "priority", "orders" })
@XmlRootElement(name = "service-request")
public class ServiceRequest {
	public static String typeId = "dac49d40-832c-4936-a531-9d55fd85ca4b";

	@XmlElement(name = "ordered-date")
	protected DateTime orderedDate;
	@XmlElement(name = "order-reason")
	protected CodableValue orderReason;
	@XmlElement(name = "ordering-provider")
	protected Person orderingProvider;
	protected CodableValue category;
	@XmlElement(required = true)
	protected CodableValue status;
	protected CodableValue priority;
	protected List<Order> orders;

	/**
	 * Gets the value of the orderedDate property.
	 * 
	 * @return possible object is {@link DateTime }
	 * 
	 */
	public DateTime getOrderedDate() {
		return orderedDate;
	}

	/**
	 * Sets the value of the orderedDate property.
	 * 
	 * @param value
	 *            allowed object is {@link DateTime }
	 * 
	 */
	public void setOrderedDate(DateTime value) {
		this.orderedDate = value;
	}

	/**
	 * Gets the value of the orderReason property.
	 * 
	 * @return possible object is {@link CodableValue }
	 * 
	 */
	public CodableValue getOrderReason() {
		return orderReason;
	}

	/**
	 * Sets the value of the orderReason property.
	 * 
	 * @param value
	 *            allowed object is {@link CodableValue }
	 * 
	 */
	public void setOrderReason(CodableValue value) {
		this.orderReason = value;
	}

	/**
	 * Gets the value of the orderingProvider property.
	 * 
	 * @return possible object is {@link Person }
	 * 
	 */
	public Person getOrderingProvider() {
		return orderingProvider;
	}

	/**
	 * Sets the value of the orderingProvider property.
	 * 
	 * @param value
	 *            allowed object is {@link Person }
	 * 
	 */
	public void setOrderingProvider(Person value) {
		this.orderingProvider = value;
	}

	/**
	 * Gets the value of the category property.
	 * 
	 * @return possible object is {@link CodableValue }
	 * 
	 */
	public CodableValue getCategory() {
		return category;
	}

	/**
	 * Sets the value of the category property.
	 * 
	 * @param value
	 *            allowed object is {@link CodableValue }
	 * 
	 */
	public void setCategory(CodableValue value) {
		this.category = value;
	}

	/**
	 * Gets the value of the status property.
	 * 
	 * @return possible object is {@link CodableValue }
	 * 
	 */
	public CodableValue getStatus() {
		return status;
	}

	/**
	 * Sets the value of the status property.
	 * 
	 * @param value
	 *            allowed object is {@link CodableValue }
	 * 
	 */
	public void setStatus(CodableValue value) {
		this.status = value;
	}

	/**
	 * Gets the value of the priority property.
	 * 
	 * @return possible object is {@link CodableValue }
	 * 
	 */
	public CodableValue getPriority() {
		return priority;
	}

	/**
	 * Sets the value of the priority property.
	 * 
	 * @param value
	 *            allowed object is {@link CodableValue }
	 * 
	 */
	public void setPriority(CodableValue value) {
		this.priority = value;
	}

	/**
	 * Gets the value of the orders property.
	 * 
	 * @return possible object is {@link Order }
	 * 
	 */
	public List<Order> getOrders() {
		if (this.orders == null) {
			this.orders = new ArrayList<Order>();
		}
		return this.orders;
	}

	/**
	 * Sets the value of the orders property.
	 * 
	 * @param orders
	 *            allowed object is {@link Order }
	 * 
	 */
	public void setOrders(List<Order> orders) {
		this.orders = orders;
	}

}