# System Design: URL-Shortener

## Design a TinyURL-like service

- TinyURL is a URL shortening service that produces short aliases for long URLs, commonly referred to as short links
- Upon clicking these short links, we are redirected to the original URLs

## Code First Mentality - Leet Code 

- This is not what the interviewer is looking for in this kind of interview
- Point out that this is not a full-fledged solution. That is not gong to work for large-scale applications
- We must fix this implementation to align with the functional and non functional requirements (FRs and NFRs) given by the interviewer
- Then based on these requirements, lay out a brief resource estimation
- Finally, we must layout the complete design when we reach this step, implementation becomes non-necessary and most probably not feasible given the limited time we have

## Functional Requirements

- Generate a unique shorter alias of a given url
- Redirect the user to the original URL given a short link
- Allow a user to delete a generated short link
- Allow us to serve at least 1500 billion URLs
- Each generated link should have a default set expiration time of 6 months, but users should be able to set the expiration time.

## Non Functional Requirements

- Availability - highly available
- Scalability - horizontally scalable with increasing demand
- Readability - links should be readable, distinguishable and typeable
- Latency - perform at low latency
- Unpredictability - short links should be highly unpredictable

## Estimations

- Suppose that we will be making use of the 62 alphanumeric characters we previously used to generate our short link
- We will be able to produce 62^n links at one time
- 62^7 ~ 3500 billion => more than enough to meet the given FRs

- Given: default storage time is set to be 6 months
- Estimation: we will roughly have 200 millions requests per month
- Result: at least 1200 million links must be stored over the same period

- Estimation: each shortened entry is estimated to take 1 KB
- Result: we will need 1.2 Terabytes of storage at any point in time

Ask the interviewer about these information, they are waiting for you to ask about it, or at least to validate the estimation you had in mind with them

## System APIs

generateShortUrl(userDetails, originalUrl, expirationTime=6) : shortUrl
redirectToOriginalUrl(userDetails, shortUrl): originalUrl
delete(userDetails, shortUrl)

## Database

- For services like URL shortening there isn’t a lot of data to store however the storage must be horizontally scalable
- The types of data that we need to store includes the user details and the mappings of the URLs
- Our service doesn’t require user registration for the generation of a short URL, so we can skip adding certain data to our database

- The stored records will have no relationships among themselves so, making use of relational databases won’t be of much use
- Since our system will be read-heavy, NoSQL is a suitable choice for storing data => MongoDB is an excellent choice
- Makes it possible to use replicas for heavy reading ensures atomicity in concurrent write operations avoids collisions in case of duplication issues

## Overall Design

<img width="1680" height="1050" alt="Pasted Graphic 31" src="https://github.com/user-attachments/assets/7baee369-13e4-4658-b86c-eb0b08a61539" />￼

- Load balancer - improves availability since distributing requests won’t cause any issues
- Cache service - might also prove essential since our problem is read intensive
- Rate limiter - limiting each users quota adds a security layer to our system

- Shortening: Each request for short link computation gets forwarded to the application service. Upon successful generation of the short link, the system sends one copy back to the user and stores the record in the database for future use.
- Redirection: Application servers, upon receiving the redirection requests, check the storage units for the required record. If found, the application servers redirect the user to the associated long url.
- Deletion: A user can delete a record with a request forwarding the user details and the associated URLs information to the database server for deletion. A system-initiated deletion can also be triggered upon an expiry time.

This design could be further expanded, by adding as many requirements and APIs as we want, and by incorporating additional components to the design.
